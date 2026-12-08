// SmartHealth - Frontend JavaScript

// Store user data
let userData = {
    profile: null,
    waterIntake: 0,
    exercises: [],
    mood: null,
    totalCalories: 0,
    totalMinutes: 0
};

// Load data from localStorage on startup
window.addEventListener('DOMContentLoaded', () => {
    loadDataFromStorage();
    initializeWaterGlasses();
    updateStats();
});

// Save data to localStorage
function saveDataToStorage() {
    localStorage.setItem('smartHealthData', JSON.stringify(userData));
}

// Load data from localStorage
function loadDataFromStorage() {
    const stored = localStorage.getItem('smartHealthData');
    if (stored) {
        userData = JSON.parse(stored);
        updateStats();
        if (userData.exercises.length > 0) {
            renderExerciseLog();
        }
        if (userData.mood) {
            displayMood(userData.mood.emoji, userData.mood.text);
        }
        if (userData.waterIntake > 0) {
            updateWaterDisplay();
        }
    }
}

// Navigation
function showSection(sectionId) {
    // Hide all sections
    document.querySelectorAll('.section').forEach(section => {
        section.classList.remove('active');
    });
    
    // Remove active class from all nav buttons
    document.querySelectorAll('.nav-btn').forEach(btn => {
        btn.classList.remove('active');
    });
    
    // Show selected section
    document.getElementById(sectionId).classList.add('active');
    
    // Add active class to clicked nav button
    const activeBtn = document.querySelector(`[data-section="${sectionId}"]`);
    if (activeBtn) {
        activeBtn.classList.add('active');
    }
}

// Add event listeners to nav buttons
document.querySelectorAll('.nav-btn').forEach(btn => {
    btn.addEventListener('click', () => {
        const section = btn.getAttribute('data-section');
        showSection(section);
    });
});

// BMI Calculator
function calculateBMI() {
    const height = parseFloat(document.getElementById('userHeight').value);
    const weight = parseFloat(document.getElementById('userWeight').value);
    
    if (height && weight) {
        const heightInMeters = height / 100;
        const bmi = (weight / (heightInMeters * heightInMeters)).toFixed(1);
        const bmiDisplay = document.getElementById('bmiDisplay');
        
        let category = '';
        let color = '';
        
        if (bmi < 18.5) {
            category = 'Underweight';
            color = '#3182ce';
        } else if (bmi < 25) {
            category = 'Normal';
            color = '#38a169';
        } else if (bmi < 30) {
            category = 'Overweight';
            color = '#dd6b20';
        } else {
            category = 'Obese';
            color = '#e53e3e';
        }
        
        bmiDisplay.innerHTML = `${bmi} - ${category}`;
        bmiDisplay.style.color = color;
    }
}

// Add event listeners for BMI calculation
document.getElementById('userHeight').addEventListener('input', calculateBMI);
document.getElementById('userWeight').addEventListener('input', calculateBMI);

// Profile Form Submission
document.getElementById('profileForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    
    // Collect form data
    const formData = {
        name: document.getElementById('userName').value,
        age: parseInt(document.getElementById('userAge').value),
        gender: document.getElementById('userGender').value,
        height: parseFloat(document.getElementById('userHeight').value),
        weight: parseFloat(document.getElementById('userWeight').value),
        activityLevel: document.querySelector('input[name="activityLevel"]:checked').value,
        goals: Array.from(document.querySelectorAll('input[name="goals"]:checked')).map(cb => cb.value),
        dietType: document.getElementById('dietType').value
    };
    
    // Calculate BMI
    const heightInMeters = formData.height / 100;
    formData.bmi = (formData.weight / (heightInMeters * heightInMeters)).toFixed(1);
    
    // Store user data
    userData.profile = formData;
    saveDataToStorage();
    
    // Generate recommendations
    await generateRecommendations(formData);
    
    // Show success modal
    showModal('Profile Saved! 🎉', 'Your personalized health plan is ready!');
    
    // Switch to recommendations section after a delay
    setTimeout(() => {
        showSection('recommendations');
    }, 2000);
});

// Generate Recommendations
async function generateRecommendations(profile) {
    const recommendations = {
        nutrition: generateNutritionRecommendations(profile),
        exercise: generateExerciseRecommendations(profile),
        sleep: generateSleepRecommendations(profile),
        wellness: generateWellnessRecommendations(profile)
    };
    
    renderRecommendations(recommendations);
}

function generateNutritionRecommendations(profile) {
    const recommendations = [];
    
    // Calculate daily calorie needs
    let bmr;
    if (profile.gender === 'male') {
        bmr = 10 * profile.weight + 6.25 * profile.height - 5 * profile.age + 5;
    } else {
        bmr = 10 * profile.weight + 6.25 * profile.height - 5 * profile.age - 161;
    }
    
    const activityMultipliers = {
        sedentary: 1.2,
        light: 1.375,
        moderate: 1.55,
        active: 1.725
    };
    
    const dailyCalories = Math.round(bmr * activityMultipliers[profile.activityLevel]);
    
    recommendations.push({
        title: 'Daily Calorie Target',
        description: `Aim for approximately ${dailyCalories} calories per day based on your activity level and goals.`
    });
    
    // Diet-specific recommendations
    const dietRecommendations = {
        balanced: 'Focus on a balanced diet with lean proteins, whole grains, fruits, and vegetables. Aim for 40% carbs, 30% protein, and 30% healthy fats.',
        vegetarian: 'Include plenty of legumes, tofu, nuts, and seeds for protein. Ensure adequate B12 and iron intake through fortified foods or supplements.',
        vegan: 'Focus on plant-based proteins like quinoa, lentils, chickpeas, and hemp seeds. Consider B12, vitamin D, and omega-3 supplements.',
        keto: 'Keep carbs under 50g daily. Focus on healthy fats (avocado, nuts, olive oil) and moderate protein. Stay hydrated and monitor electrolytes.',
        paleo: 'Eat whole, unprocessed foods. Focus on meat, fish, eggs, vegetables, fruits, nuts, and seeds. Avoid grains, legumes, and dairy.',
        mediterranean: 'Emphasize olive oil, fish, whole grains, legumes, and fresh produce. Include moderate amounts of poultry and dairy.'
    };
    
    recommendations.push({
        title: `${profile.dietType.charAt(0).toUpperCase() + profile.dietType.slice(1)} Diet Tips`,
        description: dietRecommendations[profile.dietType]
    });
    
    // Goal-specific nutrition
    if (profile.goals.includes('weight-loss')) {
        recommendations.push({
            title: 'Weight Loss Nutrition',
            description: 'Create a 500-calorie deficit for 1-2 lbs loss per week. Focus on high-protein, high-fiber foods to stay satiated. Avoid liquid calories and processed foods.'
        });
    }
    
    if (profile.goals.includes('muscle-gain')) {
        recommendations.push({
            title: 'Muscle Building Nutrition',
            description: 'Consume 1.6-2.2g protein per kg body weight. Eat in a slight calorie surplus. Include post-workout meals with protein and carbs within 2 hours of training.'
        });
    }
    
    recommendations.push({
        title: 'Hydration',
        description: 'Drink at least 8 glasses (2 liters) of water daily. Increase intake during exercise. Add a glass of water before each meal to aid digestion.'
    });
    
    recommendations.push({
        title: 'Meal Timing',
        description: 'Eat 4-5 smaller meals throughout the day to maintain energy levels. Never skip breakfast. Have your last meal 2-3 hours before bedtime.'
    });
    
    return recommendations;
}

function generateExerciseRecommendations(profile) {
    const recommendations = [];
    
    // Activity level recommendations
    const weeklyMinutes = {
        sedentary: 150,
        light: 180,
        moderate: 210,
        active: 240
    };
    
    recommendations.push({
        title: 'Weekly Exercise Goal',
        description: `Aim for at least ${weeklyMinutes[profile.activityLevel]} minutes of moderate-intensity exercise per week, spread across 4-5 days.`
    });
    
    // Goal-specific exercise
    if (profile.goals.includes('weight-loss')) {
        recommendations.push({
            title: 'Cardio for Weight Loss',
            description: 'Include 30-45 minutes of cardio 4-5 times per week. Try activities like brisk walking, jogging, cycling, or swimming. HIIT workouts are especially effective.'
        });
        
        recommendations.push({
            title: 'Strength Training',
            description: 'Add 2-3 strength training sessions weekly to preserve muscle mass and boost metabolism. Focus on compound movements like squats, lunges, and push-ups.'
        });
    }
    
    if (profile.goals.includes('muscle-gain')) {
        recommendations.push({
            title: 'Strength Training Program',
            description: 'Train 4-5 days per week with progressive overload. Focus on compound lifts: squats, deadlifts, bench press, rows. 3-4 sets of 8-12 reps per exercise.'
        });
        
        recommendations.push({
            title: 'Recovery',
            description: 'Allow 48 hours rest between training the same muscle group. Include 1-2 rest days per week. Light cardio on rest days is beneficial.'
        });
    }
    
    if (profile.goals.includes('fitness')) {
        recommendations.push({
            title: 'General Fitness Routine',
            description: 'Combine cardio and strength training. Try: 3 days cardio (30 mins), 2 days strength training, 1 day flexibility (yoga/stretching), 1 rest day.'
        });
    }
    
    recommendations.push({
        title: 'Daily Movement',
        description: 'Take 10,000 steps daily. Use stairs instead of elevators. Stand up and stretch every hour. Park farther away when running errands.'
    });
    
    recommendations.push({
        title: 'Workout Safety',
        description: 'Always warm up for 5-10 minutes before exercise. Cool down and stretch after workouts. Listen to your body and avoid overtraining. Stay hydrated.'
    });
    
    return recommendations;
}

function generateSleepRecommendations(profile) {
    const recommendations = [];
    
    const sleepHours = profile.age < 18 ? '8-10' : profile.age < 65 ? '7-9' : '7-8';
    
    recommendations.push({
        title: 'Sleep Duration',
        description: `Aim for ${sleepHours} hours of quality sleep each night. Consistent sleep schedule is more important than total hours slept.`
    });
    
    recommendations.push({
        title: 'Sleep Schedule',
        description: 'Go to bed and wake up at the same time every day, even on weekends. This regulates your circadian rhythm and improves sleep quality.'
    });
    
    recommendations.push({
        title: 'Bedtime Routine',
        description: 'Create a relaxing pre-sleep routine: dim lights 1 hour before bed, avoid screens 30 minutes before sleep, try reading or meditation, keep bedroom cool (60-67°F).'
    });
    
    recommendations.push({
        title: 'Sleep Environment',
        description: 'Make your bedroom sleep-friendly: dark curtains, comfortable mattress, quiet environment (use white noise if needed), temperature around 65°F.'
    });
    
    recommendations.push({
        title: 'Sleep Hygiene',
        description: 'Avoid caffeine after 2 PM. No heavy meals 3 hours before bed. Limit alcohol. Exercise regularly but not close to bedtime. Manage stress through relaxation techniques.'
    });
    
    if (profile.goals.includes('sleep')) {
        recommendations.push({
            title: 'Better Sleep Tips',
            description: 'Try natural sleep aids like chamomile tea, magnesium supplements, or melatonin (consult doctor first). Practice 4-7-8 breathing: inhale 4 counts, hold 7, exhale 8.'
        });
    }
    
    return recommendations;
}

function generateWellnessRecommendations(profile) {
    const recommendations = [];
    
    recommendations.push({
        title: 'Stress Management',
        description: 'Practice daily stress-relief: 10 minutes of meditation, deep breathing exercises, journaling, or mindfulness. Identify and address stressors proactively.'
    });
    
    recommendations.push({
        title: 'Mental Health',
        description: 'Maintain social connections. Spend time with loved ones. Practice gratitude daily. Seek professional help if feeling persistently down or anxious.'
    });
    
    if (profile.goals.includes('stress')) {
        recommendations.push({
            title: 'Relaxation Techniques',
            description: 'Try progressive muscle relaxation, guided imagery, or yoga. Practice mindfulness meditation for 15-20 minutes daily. Consider yoga or tai chi classes.'
        });
    }
    
    recommendations.push({
        title: 'Work-Life Balance',
        description: 'Set boundaries between work and personal time. Take regular breaks during work. Schedule leisure activities. Learn to say no to avoid overcommitment.'
    });
    
    recommendations.push({
        title: 'Nature & Sunlight',
        description: 'Spend 20-30 minutes outdoors daily. Natural light regulates mood and sleep. Take walking meetings when possible. Try "forest bathing" on weekends.'
    });
    
    recommendations.push({
        title: 'Hobbies & Joy',
        description: 'Dedicate time to activities you enjoy. Learn something new. Creative pursuits reduce stress. Laughter is therapeutic - watch comedy or spend time with fun people.'
    });
    
    recommendations.push({
        title: 'Digital Wellness',
        description: 'Limit screen time outside work hours. Have device-free meals and bedroom. Take social media breaks. Use apps mindfully, not mindlessly.'
    });
    
    if (profile.goals.includes('energy')) {
        recommendations.push({
            title: 'Energy Boosting',
            description: 'Maintain stable blood sugar with regular meals. Stay hydrated. Get morning sunlight. Exercise regularly. Manage stress. Consider vitamin D and B12 levels.'
        });
    }
    
    return recommendations;
}

function renderRecommendations(recommendations) {
    const container = document.getElementById('recommendationsContent');
    
    const html = `
        <div class="recommendation-grid">
            <div class="recommendation-category">
                <div class="category-header">
                    <span class="category-icon">🥗</span>
                    <h3>Nutrition Plan</h3>
                </div>
                <div class="recommendation-list">
                    ${recommendations.nutrition.map(rec => `
                        <div class="recommendation-item">
                            <h4>${rec.title}</h4>
                            <p>${rec.description}</p>
                        </div>
                    `).join('')}
                </div>
            </div>
            
            <div class="recommendation-category">
                <div class="category-header">
                    <span class="category-icon">🏃‍♀️</span>
                    <h3>Exercise Program</h3>
                </div>
                <div class="recommendation-list">
                    ${recommendations.exercise.map(rec => `
                        <div class="recommendation-item">
                            <h4>${rec.title}</h4>
                            <p>${rec.description}</p>
                        </div>
                    `).join('')}
                </div>
            </div>
            
            <div class="recommendation-category">
                <div class="category-header">
                    <span class="category-icon">😴</span>
                    <h3>Sleep Optimization</h3>
                </div>
                <div class="recommendation-list">
                    ${recommendations.sleep.map(rec => `
                        <div class="recommendation-item">
                            <h4>${rec.title}</h4>
                            <p>${rec.description}</p>
                        </div>
                    `).join('')}
                </div>
            </div>
            
            <div class="recommendation-category">
                <div class="category-header">
                    <span class="category-icon">🧘</span>
                    <h3>Wellness & Mental Health</h3>
                </div>
                <div class="recommendation-list">
                    ${recommendations.wellness.map(rec => `
                        <div class="recommendation-item">
                            <h4>${rec.title}</h4>
                            <p>${rec.description}</p>
                        </div>
                    `).join('')}
                </div>
            </div>
        </div>
    `;
    
    container.innerHTML = html;
}

// Water Tracker
function initializeWaterGlasses() {
    const container = document.getElementById('waterGlasses');
    container.innerHTML = '';
    
    for (let i = 0; i < 8; i++) {
        const glass = document.createElement('div');
        glass.className = 'water-glass';
        glass.innerHTML = '💧';
        glass.setAttribute('data-glass', i);
        container.appendChild(glass);
    }
    
    updateWaterDisplay();
}

function updateWaterDisplay() {
    const glasses = document.querySelectorAll('.water-glass');
    glasses.forEach((glass, index) => {
        if (index < userData.waterIntake) {
            glass.classList.add('filled');
        } else {
            glass.classList.remove('filled');
        }
    });
}

function addWater() {
    if (userData.waterIntake < 8) {
        userData.waterIntake++;
        updateWaterDisplay();
        updateStats();
        saveDataToStorage();
        
        if (userData.waterIntake === 8) {
            showModal('Great Job! 💧', 'You\'ve reached your daily water goal!');
        }
    }
}

function resetWater() {
    userData.waterIntake = 0;
    updateWaterDisplay();
    updateStats();
    saveDataToStorage();
}

// Exercise Tracker
function logExercise() {
    const type = document.getElementById('exerciseType').value;
    const duration = parseInt(document.getElementById('exerciseDuration').value);
    
    if (!duration || duration < 1) {
        return;
    }
    
    // Calculate calories (approximate)
    const caloriesPerMinute = {
        walking: 4,
        running: 10,
        cycling: 8,
        swimming: 11,
        yoga: 3,
        strength: 6
    };
    
    const calories = Math.round(duration * caloriesPerMinute[type]);
    
    const exercise = {
        type: type,
        duration: duration,
        calories: calories,
        time: new Date().toLocaleTimeString('en-US', { hour: '2-digit', minute: '2-digit' })
    };
    
    userData.exercises.push(exercise);
    userData.totalCalories += calories;
    userData.totalMinutes += duration;
    
    renderExerciseLog();
    updateStats();
    saveDataToStorage();
    
    showModal('Exercise Logged! 🏃', `Great work! You burned ${calories} calories!`);
    
    // Reset form
    document.getElementById('exerciseDuration').value = 30;
}

function renderExerciseLog() {
    const logContainer = document.getElementById('exerciseLog');
    
    if (userData.exercises.length === 0) {
        logContainer.innerHTML = '<p class="empty-log">No exercises logged today</p>';
        return;
    }
    
    const html = userData.exercises.map(ex => `
        <div class="exercise-entry">
            <div class="exercise-info">
                <div class="exercise-type">${ex.type.charAt(0).toUpperCase() + ex.type.slice(1)}</div>
                <div class="exercise-details">${ex.duration} minutes • ${ex.time}</div>
            </div>
            <div class="exercise-calories">🔥 ${ex.calories} cal</div>
        </div>
    `).join('');
    
    logContainer.innerHTML = html;
}

// Mood Tracker
function setMood(emoji, text) {
    userData.mood = { emoji, text };
    
    // Update button states
    document.querySelectorAll('.mood-btn').forEach(btn => {
        btn.classList.remove('selected');
    });
    event.target.classList.add('selected');
    
    displayMood(emoji, text);
    updateStats();
    saveDataToStorage();
}

function displayMood(emoji, text) {
    const display = document.getElementById('moodDisplay');
    display.innerHTML = `
        <div class="mood-result">
            <span class="mood-emoji">${emoji}</span>
            <span>Feeling ${text} today!</span>
        </div>
    `;
}

// Update Stats Dashboard
function updateStats() {
    document.getElementById('waterIntake').textContent = userData.waterIntake;
    document.getElementById('caloriesBurned').textContent = userData.totalCalories;
    document.getElementById('exerciseMinutes').textContent = userData.totalMinutes;
    document.getElementById('moodScore').textContent = userData.mood ? userData.mood.text : 'Great';
}

// Modal Functions
function showModal(title, message) {
    const modal = document.getElementById('successModal');
    document.getElementById('modalTitle').textContent = title;
    document.getElementById('modalMessage').textContent = message;
    modal.classList.add('show');
    
    // Auto close after 3 seconds
    setTimeout(() => {
        closeModal();
    }, 3000);
}

function closeModal() {
    document.getElementById('successModal').classList.remove('show');
}

// Close modal on background click
document.getElementById('successModal').addEventListener('click', (e) => {
    if (e.target.id === 'successModal') {
        closeModal();
    }
});
