/**
 * UserProfile Class
 * Stores user information and calculates health metrics
 */

import java.util.List;

public class UserProfile {
    private String name;
    private int age;
    private char gender; // M, F, O
    private double height; // in cm
    private double weight; // in kg
    private String activityLevel; // SEDENTARY, LIGHT, MODERATE, ACTIVE
    private List<String> goals;
    private String dietType;
    private double bmi;
    
    public UserProfile(String name, int age, char gender, double height, 
                      double weight, String activityLevel, List<String> goals, 
                      String dietType) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.height = height;
        this.weight = weight;
        this.activityLevel = activityLevel;
        this.goals = goals;
        this.dietType = dietType;
        this.bmi = calculateBMI();
    }
    
    /**
     * Calculate Body Mass Index (BMI)
     * BMI = weight (kg) / (height (m))^2
     */
    public double calculateBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }
    
    /**
     * Get BMI category
     */
    public String getBMICategory() {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal Weight";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
    
    /**
     * Calculate Basal Metabolic Rate (BMR)
     * Uses Mifflin-St Jeor Equation
     */
    public double calculateBMR() {
        double bmr;
        if (gender == 'M') {
            bmr = (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else {
            bmr = (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }
        return bmr;
    }
    
    /**
     * Calculate Total Daily Energy Expenditure (TDEE)
     * TDEE = BMR × Activity Factor
     */
    public double calculateTDEE() {
        double bmr = calculateBMR();
        double activityMultiplier;
        
        switch (activityLevel) {
            case "SEDENTARY":
                activityMultiplier = 1.2;
                break;
            case "LIGHT":
                activityMultiplier = 1.375;
                break;
            case "MODERATE":
                activityMultiplier = 1.55;
                break;
            case "ACTIVE":
                activityMultiplier = 1.725;
                break;
            default:
                activityMultiplier = 1.55;
        }
        
        return bmr * activityMultiplier;
    }
    
    /**
     * Calculate recommended daily calorie intake based on goals
     */
    public int getRecommendedCalories() {
        double tdee = calculateTDEE();
        
        if (goals.contains("WEIGHT_LOSS")) {
            return (int) (tdee - 500); // 500 calorie deficit for ~1 lb loss per week
        } else if (goals.contains("MUSCLE_GAIN")) {
            return (int) (tdee + 300); // 300 calorie surplus for muscle gain
        } else {
            return (int) tdee; // Maintenance
        }
    }
    
    /**
     * Calculate recommended protein intake (g/day)
     * Based on goals and activity level
     */
    public int getRecommendedProtein() {
        if (goals.contains("MUSCLE_GAIN")) {
            return (int) (weight * 2.0); // 2g per kg for muscle building
        } else if (goals.contains("WEIGHT_LOSS")) {
            return (int) (weight * 1.8); // 1.8g per kg to preserve muscle
        } else {
            return (int) (weight * 1.2); // 1.2g per kg for maintenance
        }
    }
    
    /**
     * Get ideal weight range based on BMI
     */
    public String getIdealWeightRange() {
        double heightInMeters = height / 100.0;
        double minWeight = 18.5 * heightInMeters * heightInMeters;
        double maxWeight = 24.9 * heightInMeters * heightInMeters;
        return String.format("%.1f - %.1f kg", minWeight, maxWeight);
    }
    
    /**
     * Get recommended weekly exercise minutes
     */
    public int getRecommendedExerciseMinutes() {
        int baseMinutes = 150; // WHO recommendation
        
        if (goals.contains("WEIGHT_LOSS")) {
            baseMinutes += 90; // Additional 90 minutes for weight loss
        }
        if (goals.contains("FITNESS")) {
            baseMinutes += 60; // Additional 60 minutes for fitness
        }
        
        return baseMinutes;
    }
    
    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public char getGender() { return gender; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public String getActivityLevel() { return activityLevel; }
    public List<String> getGoals() { return goals; }
    public String getDietType() { return dietType; }
    public double getBMI() { return bmi; }
    
    // Setters
    public void setWeight(double weight) {
        this.weight = weight;
        this.bmi = calculateBMI();
    }
    
    public void setActivityLevel(String activityLevel) {
        this.activityLevel = activityLevel;
    }
    
    public void addGoal(String goal) {
        if (!goals.contains(goal)) {
            goals.add(goal);
        }
    }
    
    @Override
    public String toString() {
        return String.format("UserProfile: %s, Age: %d, BMI: %.1f, Activity: %s", 
                           name, age, bmi, activityLevel);
    }
}
