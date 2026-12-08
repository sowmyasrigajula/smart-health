/**
 * RecommendationEngine Class
 * Generates personalized health recommendations based on user profile
 */

import java.util.*;

public class RecommendationEngine {
    
    public HealthRecommendations generateRecommendations(UserProfile user) {
        HealthRecommendations recommendations = new HealthRecommendations();
        
        // Generate recommendations for each category
        recommendations.setNutritionRecommendations(generateNutritionRecommendations(user));
        recommendations.setExerciseRecommendations(generateExerciseRecommendations(user));
        recommendations.setSleepRecommendations(generateSleepRecommendations(user));
        recommendations.setWellnessRecommendations(generateWellnessRecommendations(user));
        
        return recommendations;
    }
    
    private List<String> generateNutritionRecommendations(UserProfile user) {
        List<String> recommendations = new ArrayList<>();
        
        // Calorie recommendation
        int calories = user.getRecommendedCalories();
        recommendations.add(String.format("Daily Calorie Target: %d calories based on your " +
                          "activity level and goals.", calories));
        
        // Protein recommendation
        int protein = user.getRecommendedProtein();
        recommendations.add(String.format("Protein Intake: Consume %dg of protein daily " +
                          "(%.1fg per kg body weight).", protein, protein / user.getWeight()));
        
        // Diet-specific recommendations
        String dietAdvice = getDietSpecificAdvice(user.getDietType());
        recommendations.add(dietAdvice);
        
        // Macronutrient distribution
        String macros = getMacronutrientDistribution(user);
        recommendations.add(macros);
        
        // Goal-specific nutrition
        for (String goal : user.getGoals()) {
            switch (goal) {
                case "WEIGHT_LOSS":
                    recommendations.add("Weight Loss: Create a 500-calorie deficit. Focus on " +
                        "high-protein, high-fiber foods. Eat slowly and practice mindful eating. " +
                        "Avoid sugary drinks and processed foods.");
                    break;
                case "MUSCLE_GAIN":
                    recommendations.add("Muscle Building: Eat in a 300-calorie surplus. " +
                        "Consume protein with every meal. Include post-workout nutrition " +
                        "within 2 hours. Focus on complex carbs and healthy fats.");
                    break;
                case "ENERGY":
                    recommendations.add("Energy Boost: Eat 5-6 small meals throughout the day. " +
                        "Include complex carbohydrates. Stay hydrated. Limit caffeine after 2 PM. " +
                        "Include iron-rich foods and B vitamins.");
                    break;
            }
        }
        
        // Hydration
        int waterIntake = calculateWaterIntake(user);
        recommendations.add(String.format("Hydration: Drink at least %d glasses (%.1f liters) " +
                          "of water daily. Increase during exercise.", 
                          waterIntake, waterIntake * 0.25));
        
        // Meal timing
        recommendations.add("Meal Timing: Eat breakfast within 1 hour of waking. " +
                          "Space meals 3-4 hours apart. Have your last meal 2-3 hours before bed. " +
                          "Never skip meals.");
        
        // Micronutrients
        recommendations.add("Micronutrients: Include a variety of colorful vegetables and fruits. " +
                          "Consider a multivitamin if diet restrictions exist. Get adequate " +
                          "vitamin D, B12, iron, and omega-3 fatty acids.");
        
        return recommendations;
    }
    
    private List<String> generateExerciseRecommendations(UserProfile user) {
        List<String> recommendations = new ArrayList<>();
        
        // Weekly exercise minutes
        int weeklyMinutes = user.getRecommendedExerciseMinutes();
        recommendations.add(String.format("Weekly Exercise Goal: %d minutes of moderate-intensity " +
                          "exercise per week (%.0f minutes per session, 5 days).", 
                          weeklyMinutes, weeklyMinutes / 5.0));
        
        // Activity level specific advice
        String activityAdvice = getActivityLevelAdvice(user.getActivityLevel());
        recommendations.add(activityAdvice);
        
        // Goal-specific exercise
        for (String goal : user.getGoals()) {
            switch (goal) {
                case "WEIGHT_LOSS":
                    recommendations.add("Weight Loss Exercise: 30-45 minutes cardio 5x/week. " +
                        "Include HIIT 2x/week (20-30 min). Add strength training 2-3x/week " +
                        "to preserve muscle. Try: running, cycling, swimming, brisk walking.");
                    break;
                case "MUSCLE_GAIN":
                    recommendations.add("Muscle Building: 4-5 strength training sessions weekly. " +
                        "Focus on compound lifts: squats, deadlifts, bench press, rows. " +
                        "3-4 sets × 8-12 reps. Progressive overload is key. Rest 48h between " +
                        "training same muscle groups.");
                    break;
                case "FITNESS":
                    recommendations.add("General Fitness: Balance cardio and strength. " +
                        "3 days cardio (30 min), 2 days strength training, 1 day flexibility " +
                        "(yoga/stretching), 1 rest day. Focus on functional movements.");
                    break;
            }
        }
        
        // Daily movement
        int steps = calculateDailySteps(user);
        recommendations.add(String.format("Daily Movement: Aim for %,d steps per day. " +
                          "Take stairs instead of elevators. Stand every hour. " +
                          "Park farther away when possible.", steps));
        
        // Workout structure
        recommendations.add("Workout Structure: Always warm up 5-10 minutes before exercise. " +
                          "Cool down and stretch after workouts. Progressive overload: " +
                          "gradually increase intensity, duration, or weight.");
        
        // Exercise safety
        recommendations.add("Safety: Listen to your body. Take rest days when needed. " +
                          "Stay hydrated during workouts. Use proper form to prevent injuries. " +
                          "Consult doctor before starting intensive exercise programs.");
        
        // Recovery
        recommendations.add("Recovery: Get adequate sleep (7-9 hours). Include rest days. " +
                          "Consider active recovery (light walking, yoga). Stay hydrated. " +
                          "Stretch regularly. Consider foam rolling for muscle soreness.");
        
        return recommendations;
    }
    
    private List<String> generateSleepRecommendations(UserProfile user) {
        List<String> recommendations = new ArrayList<>();
        
        // Sleep duration
        String sleepHours = getSleepDuration(user.getAge());
        recommendations.add(String.format("Sleep Duration: Aim for %s hours of quality sleep " +
                          "each night. Consistency is more important than total hours.", sleepHours));
        
        // Sleep schedule
        recommendations.add("Sleep Schedule: Go to bed and wake up at the same time every day, " +
                          "even on weekends. This regulates your circadian rhythm and improves " +
                          "sleep quality significantly.");
        
        // Bedtime routine
        recommendations.add("Bedtime Routine: Create a relaxing pre-sleep routine 1 hour before bed. " +
                          "Dim lights, avoid screens 30 minutes before sleep, read or meditate. " +
                          "Keep bedroom cool (60-67°F/15-19°C).");
        
        // Sleep environment
        recommendations.add("Sleep Environment: Make bedroom dark (blackout curtains). " +
                          "Keep it quiet (use white noise if needed). Comfortable mattress and pillows. " +
                          "Temperature around 65°F/18°C. Reserve bed for sleep only.");
        
        // Sleep hygiene
        recommendations.add("Sleep Hygiene: No caffeine after 2 PM. Avoid heavy meals 3 hours " +
                          "before bed. Limit alcohol. Exercise regularly but not close to bedtime. " +
                          "Manage stress through relaxation techniques.");
        
        // Goal-specific sleep advice
        if (user.getGoals().contains("SLEEP")) {
            recommendations.add("Better Sleep Tips: Try natural aids like chamomile tea or " +
                              "magnesium (consult doctor). Practice 4-7-8 breathing: " +
                              "inhale 4 counts, hold 7, exhale 8. Avoid naps after 3 PM. " +
                              "Expose yourself to natural light in the morning.");
        }
        
        // Sleep quality indicators
        recommendations.add("Monitor Sleep Quality: You should fall asleep within 20 minutes. " +
                          "Wake up feeling refreshed. Stay asleep through the night. " +
                          "If problems persist for 2+ weeks, consult a healthcare provider.");
        
        return recommendations;
    }
    
    private List<String> generateWellnessRecommendations(UserProfile user) {
        List<String> recommendations = new ArrayList<>();
        
        // Stress management
        recommendations.add("Stress Management: Practice daily stress-relief for 10-15 minutes. " +
                          "Try meditation, deep breathing (box breathing: 4-4-4-4), journaling, " +
                          "or mindfulness. Identify and address stressors proactively.");
        
        // Mental health
        recommendations.add("Mental Health: Maintain social connections. Spend quality time with " +
                          "loved ones. Practice gratitude daily (write 3 things you're grateful for). " +
                          "Seek professional help if feeling persistently down or anxious.");
        
        // Goal-specific wellness
        if (user.getGoals().contains("STRESS")) {
            recommendations.add("Stress Reduction: Try progressive muscle relaxation, guided imagery, " +
                              "or yoga. Practice mindfulness meditation 15-20 minutes daily. " +
                              "Consider yoga or tai chi classes. Limit news and social media exposure.");
        }
        
        // Work-life balance
        recommendations.add("Work-Life Balance: Set clear boundaries between work and personal time. " +
                          "Take regular breaks during work (5 min every hour). Schedule leisure activities. " +
                          "Learn to say no to avoid overcommitment. Take vacation days.");
        
        // Nature and sunlight
        recommendations.add("Nature & Sunlight: Spend 20-30 minutes outdoors daily. " +
                          "Natural light regulates mood and sleep. Take walking meetings when possible. " +
                          "Try 'forest bathing' (spending time in nature) on weekends.");
        
        // Hobbies and joy
        recommendations.add("Hobbies & Joy: Dedicate time to activities you enjoy. " +
                          "Learn something new regularly. Creative pursuits reduce stress. " +
                          "Laughter is therapeutic - watch comedy or spend time with fun people.");
        
        // Digital wellness
        recommendations.add("Digital Wellness: Limit screen time outside work hours. " +
                          "Have device-free meals and bedroom. Take social media breaks. " +
                          "Use apps mindfully, not mindlessly. Enable 'Do Not Disturb' mode.");
        
        // Mindfulness practices
        recommendations.add("Mindfulness: Practice being present. Try 5-5-5 technique: " +
                          "5 things you see, 5 things you hear, 5 things you feel. " +
                          "Mindful eating: eat slowly, savor food. Single-task instead of multitask.");
        
        // Social connections
        recommendations.add("Social Health: Regular social interaction is crucial. " +
                          "Join clubs or groups with similar interests. Volunteer in your community. " +
                          "Maintain existing friendships. Quality over quantity in relationships.");
        
        return recommendations;
    }
    
    // Helper methods
    
    private String getDietSpecificAdvice(String dietType) {
        switch (dietType) {
            case "BALANCED":
                return "Balanced Diet: Focus on lean proteins (chicken, fish), whole grains " +
                       "(brown rice, quinoa), fruits, vegetables, and healthy fats. " +
                       "Aim for 40% carbs, 30% protein, 30% fats.";
            case "VEGETARIAN":
                return "Vegetarian Diet: Include plenty of legumes, tofu, nuts, and seeds for protein. " +
                       "Ensure adequate B12 and iron through fortified foods or supplements. " +
                       "Combine different protein sources for complete amino acids.";
            case "VEGAN":
                return "Vegan Diet: Focus on plant-based proteins: quinoa, lentils, chickpeas, hemp seeds. " +
                       "Consider B12, vitamin D, and omega-3 supplements. Include fortified plant milks. " +
                       "Ensure adequate iron and zinc intake.";
            case "KETO":
                return "Ketogenic Diet: Keep carbs under 50g daily (net carbs under 20g for ketosis). " +
                       "Focus on healthy fats (avocado, nuts, olive oil) and moderate protein. " +
                       "Stay hydrated and monitor electrolytes (sodium, potassium, magnesium).";
            case "PALEO":
                return "Paleo Diet: Eat whole, unprocessed foods. Focus on meat, fish, eggs, " +
                       "vegetables, fruits, nuts, and seeds. Avoid grains, legumes, dairy, " +
                       "and processed foods. Emphasize quality and organic when possible.";
            case "MEDITERRANEAN":
                return "Mediterranean Diet: Emphasize olive oil, fish (omega-3), whole grains, " +
                       "legumes, and fresh produce. Include moderate amounts of poultry and dairy. " +
                       "Limit red meat. Enjoy meals with family and friends.";
            default:
                return "Follow a balanced diet with variety from all food groups.";
        }
    }
    
    private String getMacronutrientDistribution(UserProfile user) {
        if (user.getGoals().contains("MUSCLE_GAIN")) {
            return "Macros for Muscle Gain: 30-35% protein, 45-50% carbs, 20-25% fats. " +
                   "Focus on timing protein around workouts.";
        } else if (user.getGoals().contains("WEIGHT_LOSS")) {
            return "Macros for Weight Loss: 35-40% protein, 30-35% carbs, 25-30% fats. " +
                   "Higher protein helps preserve muscle and increases satiety.";
        } else if (user.getDietType().equals("KETO")) {
            return "Keto Macros: 70-75% fats, 20-25% protein, 5-10% carbs (20-50g net carbs).";
        } else {
            return "Balanced Macros: 40% carbs, 30% protein, 30% fats. Adjust based on activity and goals.";
        }
    }
    
    private int calculateWaterIntake(UserProfile user) {
        // Base: 8 glasses (2 liters)
        int glasses = 8;
        
        // Add based on weight (30ml per kg = additional glasses)
        glasses += (int) (user.getWeight() * 0.03 / 0.25);
        
        // Add based on activity level
        if (user.getActivityLevel().equals("ACTIVE")) {
            glasses += 2;
        } else if (user.getActivityLevel().equals("MODERATE")) {
            glasses += 1;
        }
        
        return Math.min(glasses, 15); // Cap at 15 glasses
    }
    
    private String getActivityLevelAdvice(String activityLevel) {
        switch (activityLevel) {
            case "SEDENTARY":
                return "Current Activity: Sedentary. Start with 20-30 minute walks daily. " +
                       "Gradually increase intensity. Take standing breaks every hour. " +
                       "Set phone reminders to move.";
            case "LIGHT":
                return "Current Activity: Light. Increase frequency to 4-5 days per week. " +
                       "Add variety to your routine. Try new activities to stay motivated. " +
                       "Gradually increase intensity.";
            case "MODERATE":
                return "Current Activity: Moderate. Great work! Maintain consistency. " +
                       "Consider adding intensity or trying new challenges. " +
                       "Ensure adequate recovery between sessions.";
            case "ACTIVE":
                return "Current Activity: Very Active. Excellent! Ensure proper recovery and nutrition. " +
                       "Vary your routine to prevent overtraining. Listen to your body. " +
                       "Consider working with a trainer for optimization.";
            default:
                return "Maintain regular physical activity appropriate for your level.";
        }
    }
    
    private int calculateDailySteps(UserProfile user) {
        int baseSteps = 8000;
        
        if (user.getGoals().contains("WEIGHT_LOSS")) {
            baseSteps = 10000;
        } else if (user.getGoals().contains("FITNESS")) {
            baseSteps = 10000;
        }
        
        return baseSteps;
    }
    
    private String getSleepDuration(int age) {
        if (age < 18) {
            return "8-10";
        } else if (age < 65) {
            return "7-9";
        } else {
            return "7-8";
        }
    }
}
