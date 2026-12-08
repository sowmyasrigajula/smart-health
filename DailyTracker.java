/**
 * DailyTracker Class
 * Tracks daily health activities: water intake, exercise, mood
 */

import java.util.*;
import java.time.LocalDate;

public class DailyTracker {
    private LocalDate date;
    private int waterIntake; // Number of glasses
    private List<Exercise> exercises;
    private String mood;
    private int totalCaloriesBurned;
    private int totalExerciseMinutes;
    
    public DailyTracker() {
        this.date = LocalDate.now();
        this.waterIntake = 0;
        this.exercises = new ArrayList<>();
        this.mood = "Not Set";
        this.totalCaloriesBurned = 0;
        this.totalExerciseMinutes = 0;
    }
    
    // Water tracking
    public void addWaterIntake(int glasses) {
        this.waterIntake += glasses;
    }
    
    public int getTotalWater() {
        return waterIntake;
    }
    
    public double getWaterInLiters() {
        return waterIntake * 0.25; // Assuming 250ml per glass
    }
    
    public boolean isWaterGoalMet() {
        return waterIntake >= 8; // Goal: 8 glasses
    }
    
    // Exercise tracking
    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
        totalCaloriesBurned += exercise.getCaloriesBurned();
        totalExerciseMinutes += exercise.getDuration();
    }
    
    public List<Exercise> getExercises() {
        return exercises;
    }
    
    public int getTotalCaloriesBurned() {
        return totalCaloriesBurned;
    }
    
    public int getTotalExerciseMinutes() {
        return totalExerciseMinutes;
    }
    
    public boolean isExerciseGoalMet() {
        return totalExerciseMinutes >= 30; // Goal: 30 minutes daily
    }
    
    // Mood tracking
    public void setMood(String mood) {
        this.mood = mood;
    }
    
    public String getMood() {
        return mood;
    }
    
    // Display summary
    public void displaySummary() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   DAILY HEALTH SUMMARY - " + date);
        System.out.println("=".repeat(60));
        
        // Water intake
        System.out.println("\n[WATER] Intake:");
        System.out.println("   Consumed: " + waterIntake + " glasses (" + 
                         String.format("%.2f", getWaterInLiters()) + " liters)");
        System.out.println("   Goal: 8 glasses (2 liters)");
        System.out.println("   Status: " + (isWaterGoalMet() ? "[GOAL MET!]" : 
                         "[REMAINING: " + (8 - waterIntake) + " glasses to go]"));
        
        // Exercise
        System.out.println("\n[EXERCISE] Summary:");
        System.out.println("   Total Time: " + totalExerciseMinutes + " minutes");
        System.out.println("   Total Calories: ~" + totalCaloriesBurned + " burned");
        System.out.println("   Exercises Logged: " + exercises.size());
        System.out.println("   Status: " + (isExerciseGoalMet() ? "[GOAL MET!]" : 
                         "[REMAINING: " + (30 - totalExerciseMinutes) + " minutes to daily goal]"));
        
        if (!exercises.isEmpty()) {
            System.out.println("\n   Details:");
            for (int i = 0; i < exercises.size(); i++) {
                Exercise ex = exercises.get(i);
                System.out.println("   " + (i + 1) + ". " + ex.getType() + 
                                 " - " + ex.getDuration() + " min (~" + 
                                 ex.getCaloriesBurned() + " cal)");
            }
        }
        
        // Mood
        System.out.println("\n[MOOD]:");
        System.out.println("   Current: " + mood);
        
        // Overall health score
        int healthScore = calculateHealthScore();
        System.out.println("\n[HEALTH SCORE] Today's Score: " + healthScore + "/100");
        System.out.println("   " + getHealthScoreMessage(healthScore));
        
        System.out.println("\n" + "=".repeat(60));
    }
    
    // Calculate overall health score
    private int calculateHealthScore() {
        int score = 0;
        
        // Water (max 30 points)
        score += Math.min(30, (waterIntake * 30) / 8);
        
        // Exercise (max 40 points)
        score += Math.min(40, (totalExerciseMinutes * 40) / 60);
        
        // Mood (max 30 points)
        if (mood.contains("Great")) {
            score += 30;
        } else if (mood.contains("Good")) {
            score += 25;
        } else if (mood.contains("Okay")) {
            score += 15;
        } else if (mood.contains("Low") || mood.contains("Stressed")) {
            score += 10;
        }
        
        return score;
    }
    
    private String getHealthScoreMessage(int score) {
        if (score >= 90) {
            return "Excellent! You're crushing your health goals!";
        } else if (score >= 75) {
            return "Great work! You're making solid progress!";
        } else if (score >= 60) {
            return "Good effort! Keep building those healthy habits!";
        } else if (score >= 40) {
            return "You're on the right track! Small steps add up!";
        } else {
            return "Every journey starts with a single step. You got this!";
        }
    }
    
    // Reset tracker (for new day)
    public void reset() {
        this.date = LocalDate.now();
        this.waterIntake = 0;
        this.exercises.clear();
        this.mood = "Not Set";
        this.totalCaloriesBurned = 0;
        this.totalExerciseMinutes = 0;
    }
    
    // Get date
    public LocalDate getDate() {
        return date;
    }
}
