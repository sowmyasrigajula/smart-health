# 📖 SmartHealth - Complete Usage Guide

## Quick Start

### Web Application (Easiest)
1. Double-click **`index.html`**
2. Your web browser will open automatically
3. Start using the application immediately!

### Java Application
**Option 1: Using Batch File (Windows)**
1. Double-click **`run.bat`**
2. The program will compile and run automatically

**Option 2: Manual Compilation**
```bash
# Compile
javac -encoding UTF-8 HealthRecommendationSystem.java UserProfile.java RecommendationEngine.java HealthRecommendations.java DailyTracker.java Exercise.java

# Run
java HealthRecommendationSystem
```

---

## 🌐 Web Application Guide

### Navigation
The app has 4 main sections accessible from the top menu:

#### 1. 🏠 Home
- **Dashboard**: View your daily health statistics at a glance
  - Water intake counter
  - Calories burned today
  - Exercise minutes logged
  - Current mood
- **Features Overview**: Learn what SmartHealth can do for you

#### 2. 👤 Profile
Complete your health profile to get personalized recommendations:

**Basic Information:**
- Name
- Age (10-100 years)
- Gender (Male/Female/Other)
- Height in centimeters (e.g., 170)
- Weight in kilograms (e.g., 65)
- **BMI Auto-Calculate**: Updates automatically as you type

**Activity Level:** Choose one:
- 🛋️ **Sedentary**: Little to no exercise
- 🚶 **Light**: Exercise 1-3 days/week
- 🏃 **Moderate**: Exercise 3-5 days/week  
- 💪 **Very Active**: Exercise 6-7 days/week

**Health Goals:** Select all that apply:
- 📉 Weight Loss
- 💪 Muscle Gain
- 🏃 Improve Fitness
- ⚡ More Energy
- 😴 Better Sleep
- 🧘 Reduce Stress

**Diet Type:** Choose your preference:
- Balanced (standard healthy eating)
- Vegetarian (no meat)
- Vegan (no animal products)
- Keto (low carb, high fat)
- Paleo (whole foods, no grains)
- Mediterranean (olive oil, fish based)

**After submitting**, you'll get instant personalized recommendations!

#### 3. 📋 My Plan (Recommendations)
View your personalized health plan across 4 categories:

**🥗 Nutrition Plan**
- Daily calorie target based on your goals
- Protein intake recommendations
- Diet-specific meal tips
- Macro nutrient breakdown
- Hydration guidelines
- Meal timing advice

**🏃 Exercise Program**
- Weekly exercise minutes goal
- Activity level specific advice
- Goal-based workout plans
- Daily step targets
- Safety and recovery tips

**😴 Sleep Optimization**
- Recommended sleep duration for your age
- Sleep schedule tips
- Bedtime routine suggestions
- Environment optimization
- Sleep hygiene practices

**🧘 Wellness & Mental Health**
- Stress management techniques
- Mental health maintenance
- Work-life balance tips
- Nature and sunlight benefits
- Digital wellness advice
- Mindfulness practices

#### 4. 📊 Tracker
Track your daily health activities:

**💧 Water Tracker**
- Goal: 8 glasses per day
- Click "+ Add Glass" to log water
- Visual feedback with water glass icons
- Reset button to start fresh
- Progress saves automatically

**🏃 Exercise Logger**
- Select exercise type:
  - Walking (4 cal/min)
  - Running (10 cal/min)
  - Cycling (8 cal/min)
  - Swimming (11 cal/min)
  - Yoga (3 cal/min)
  - Strength Training (6 cal/min)
- Enter duration in minutes
- Automatic calorie calculation
- View exercise history with timestamps
- All entries logged for the day

**😊 Mood Tracker**
- Select how you're feeling:
  - 😄 Great
  - 😊 Good
  - 😐 Okay
  - 😔 Low
  - 😫 Stressed
- Track emotional wellness
- Mood displayed on dashboard

### Tips for Web App
- **Data Persistence**: Your data is saved in browser localStorage
- **Clear Data**: Clear browser cache to reset all data
- **Privacy**: No data is sent to any server - everything stays on your device
- **Multiple Profiles**: Use different browsers for different profiles

---

## ☕ Java Application Guide

### Main Menu Flow

#### Step 1: Profile Creation
You'll be prompted to enter:

```
Enter your name: John Doe
Enter your age: 30
Enter your gender (M/F/O): M
Enter your height (cm): 175
Enter your weight (kg): 75

Activity Levels:
1. Sedentary (Little to no exercise)
2. Light (Exercise 1-3 days/week)
3. Moderate (Exercise 3-5 days/week)
4. Very Active (Exercise 6-7 days/week)
Select your activity level (1-4): 3

Health Goals (enter numbers separated by commas, e.g., 1,3,5):
1. Weight Loss
2. Muscle Gain
3. Improve Fitness
4. More Energy
5. Better Sleep
6. Reduce Stress
Your goals: 1,3

Diet Preferences:
1. Balanced
2. Vegetarian
3. Vegan
4. Keto
5. Paleo
6. Mediterranean
Select your diet type (1-6): 1
```

**After entering your profile:**
- BMI is automatically calculated
- BMI category displayed (Underweight/Normal/Overweight/Obese)

#### Step 2: View Recommendations
Detailed recommendations are displayed in 4 categories:

**[NUTRITION] RECOMMENDATIONS:**
- Daily calorie target calculation
- Protein requirements
- Diet-specific guidelines
- Macronutrient distribution
- Goal-specific nutrition advice
- Hydration recommendations
- Meal timing suggestions
- Micronutrient tips

**[EXERCISE] RECOMMENDATIONS:**
- Weekly exercise goal in minutes
- Activity level specific advice
- Goal-based exercise programs
- Daily step targets
- Workout structure guidance
- Safety precautions
- Recovery tips

**[SLEEP] RECOMMENDATIONS:**
- Age-appropriate sleep duration
- Sleep schedule consistency tips
- Bedtime routine suggestions
- Sleep environment optimization
- Sleep hygiene practices
- Quality indicators

**[WELLNESS] RECOMMENDATIONS:**
- Stress management techniques
- Mental health tips
- Work-life balance strategies
- Nature and sunlight benefits
- Hobbies and joy
- Digital wellness
- Mindfulness practices
- Social health

#### Step 3: Daily Tracking Menu

```
1. Log Water Intake
2. Log Exercise
3. Log Mood
4. View Today's Summary
5. Exit
```

**Option 1: Log Water Intake**
```
How many glasses of water? 2
✓ Water logged! Total today: 2 glasses
```

**Option 2: Log Exercise**
```
Exercise Types:
1. Walking  2. Running  3. Cycling
4. Swimming 5. Yoga     6. Strength Training
Select type (1-6): 2
Duration (minutes): 30
✓ Exercise logged! Calories burned: ~300
```

**Option 3: Log Mood**
```
How are you feeling?
1. Great  2. Good  3. Okay
4. Low    5. Stressed
Select mood (1-5): 1
✓ Mood logged: Great
```

**Option 4: View Today's Summary**
Displays comprehensive daily summary:
```
============================================================
   DAILY HEALTH SUMMARY - 2026-12-07
============================================================

[WATER] Intake:
   Consumed: 6 glasses (1.50 liters)
   Goal: 8 glasses (2 liters)
   Status: [REMAINING: 2 glasses to go]

[EXERCISE] Summary:
   Total Time: 45 minutes
   Total Calories: ~400 burned
   Exercises Logged: 2
   Status: [GOAL MET!]

   Details:
   1. Running - 30 min (~300 cal)
   2. Yoga - 15 min (~45 cal)

[MOOD]:
   Current: Great

[HEALTH SCORE] Today's Score: 85/100
   Great work! You're making solid progress!

============================================================
```

**Option 5: Exit**
- Ends the tracking session
- Shows farewell message
- Note: Data is not saved between sessions in Java version

---

## 💡 Tips & Best Practices

### For Maximum Benefit

**1. Be Honest with Your Profile**
- Accurate weight and height give better BMI calculations
- Truthful activity level ensures appropriate recommendations
- Select all relevant goals for comprehensive advice

**2. Set Realistic Goals**
- Start with 1-2 primary goals
- Weight loss: Aim for 1-2 lbs per week
- Muscle gain: Be patient, it takes time
- Fitness: Consistency over intensity

**3. Track Consistently**
- Log water intake throughout the day
- Record exercises immediately after completing them
- Track mood at the same time each day

**4. Follow Recommendations Gradually**
- Don't change everything at once
- Implement one new habit per week
- Build sustainable routines

**5. Monitor Progress**
- Check your health score daily (Java version)
- Review stats dashboard (Web version)
- Adjust profile as you progress

### Common Questions

**Q: How accurate are the calorie calculations?**
A: Calorie burns are estimates based on average values. Actual burn varies by weight, intensity, and individual metabolism.

**Q: Can I change my profile after creating it?**
- **Web**: Yes, just edit the form and resubmit
- **Java**: Restart the application to create a new profile

**Q: Why isn't my data saved in the Java version?**
A: The Java version stores data in memory only. Use the web version for persistent tracking.

**Q: What if I have multiple health conditions?**
A: This app provides general wellness guidance. Always consult healthcare professionals for medical advice.

**Q: How often should I update my weight?**
A: Weekly weigh-ins are recommended, preferably at the same time of day.

---

## 🔧 Troubleshooting

### Web Application

**Problem: Page doesn't load properly**
- Solution: Clear browser cache and reload
- Try a different modern browser

**Problem: Data disappeared**
- Solution: Check if you're in incognito/private mode (doesn't save data)
- Browser cache may have been cleared

**Problem: Buttons not working**
- Solution: Enable JavaScript in browser settings
- Check browser console for errors (F12)

### Java Application

**Problem: "javac is not recognized"**
- Solution: Install Java JDK from [oracle.com/java](https://www.oracle.com/java/)
- Add Java to system PATH

**Problem: Compilation errors with special characters**
- Solution: Use `-encoding UTF-8` flag when compiling
- Or use the provided `run.bat` file

**Problem: Scanner input issues**
- Solution: Type inputs carefully, hit Enter after each
- Ensure correct format (numbers where expected, commas for multiple selections)

---

## 📊 Understanding Your Metrics

### BMI (Body Mass Index)
```
BMI = Weight (kg) / Height (m)²
```
- **< 18.5**: Underweight
- **18.5 - 24.9**: Normal Weight
- **25.0 - 29.9**: Overweight
- **≥ 30.0**: Obese

**Note**: BMI doesn't account for muscle mass or body composition.

### BMR (Basal Metabolic Rate)
Calories your body burns at rest:
- **Men**: 10×weight + 6.25×height - 5×age + 5
- **Women**: 10×weight + 6.25×height - 5×age - 161

### TDEE (Total Daily Energy Expenditure)
Total calories burned per day:
```
TDEE = BMR × Activity Multiplier
```
- Sedentary: BMR × 1.2
- Light: BMR × 1.375
- Moderate: BMR × 1.55
- Very Active: BMR × 1.725

### Health Score (Java App)
Calculated from:
- **Water** (30 points): (glasses/8) × 30
- **Exercise** (40 points): (minutes/60) × 40
- **Mood** (30 points): Great=30, Good=25, Okay=15, Low/Stressed=10

**Score Ranges:**
- **90-100**: Excellent! 
- **75-89**: Great work!
- **60-74**: Good effort!
- **40-59**: On the right track!
- **0-39**: Keep going!

---

## 🎯 Sample Success Stories

### Weight Loss Journey
**Profile:** Age 35, 180cm, 95kg, Sedentary, Goal: Weight Loss
**Recommendations:** 2000 calories/day, 170g protein, 30 min cardio 5×/week
**Results after 3 months:** Lost 10kg, improved energy, better sleep

### Fitness Transformation
**Profile:** Age 28, 165cm, 60kg, Light activity, Goal: Improve Fitness
**Recommendations:** 2200 calories/day, mix cardio & strength 4×/week
**Results after 2 months:** Increased strength, better endurance, more confident

### Stress Reduction
**Profile:** Age 42, 175cm, 80kg, Moderate activity, Goal: Reduce Stress
**Recommendations:** Mindfulness 15 min/day, work-life balance, 8h sleep
**Results after 1 month:** Lower stress levels, better sleep quality, improved mood

---

## 📞 Support & Feedback

### Need Help?
1. Review this guide thoroughly
2. Check the README.md file
3. Review code comments for technical details
4. Consult healthcare professionals for medical advice

### Feedback
This is an educational project. Feel free to:
- Modify recommendations to suit your needs
- Add new features
- Customize calculations
- Improve UI/UX

---

## ⚠️ Important Disclaimers

1. **Not Medical Advice**: This app provides general wellness information, not medical advice
2. **Consult Professionals**: Always consult healthcare providers before starting new diet/exercise programs
3. **Individual Variation**: Results vary by person; listen to your body
4. **Safety First**: Stop any exercise causing pain or discomfort
5. **Medication Interactions**: Some recommendations may interact with medications
6. **Pre-existing Conditions**: Adjust advice for your specific health conditions

---

## 🌟 Make It Your Own

### Customization Ideas

**Web Version:**
- Change color scheme in `style.css`
- Add new exercise types in `script.js`
- Create custom recommendation categories
- Add charts and graphs
- Implement data export

**Java Version:**
- Adjust calorie multipliers in `Exercise.java`
- Modify BMI categories in `UserProfile.java`
- Add new diet types in `RecommendationEngine.java`
- Create data persistence (file saving)
- Add weekly/monthly summaries

---

**💚 Remember: Your health journey is unique. Small, consistent steps lead to lasting change!**

**Start today, stay consistent, and celebrate every milestone!** 🎉
