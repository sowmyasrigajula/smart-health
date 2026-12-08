/**
 * SmartHealth - Healthy Lifestyle Recommendation System
 * Main Backend Application
 */

import java.util.*;

public class HealthRecommendationSystem {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=".repeat(60));
        System.out.println("   💪 SMARTHEALTH - HEALTHY LIFESTYLE RECOMMENDATION   ");
        System.out.println("=".repeat(60));
        
        // Collect user information
        UserProfile user = collectUserProfile(scanner);
        
        // Generate recommendations
        RecommendationEngine engine = new RecommendationEngine();
        HealthRecommendations recommendations = engine.generateRecommendations(user);
        
        // Display recommendations
        displayRecommendations(user, recommendations);
        
        // Offer daily tracking
        performDailyTracking(scanner, user);
        
        scanner.close();
    }
    
    private static UserProfile collectUserProfile(Scanner scanner) {
        System.out.println("\n[Profile Setup] Let's create your health profile...\n");
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        
        System.out.print("Enter your gender (M/F/O): ");
        char gender = scanner.next().toUpperCase().charAt(0);
        
        System.out.print("Enter your height (cm): ");
        double height = scanner.nextDouble();
        
        System.out.print("Enter your weight (kg): ");
        double weight = scanner.nextDouble();
        
        System.out.println("\nActivity Levels:");
        System.out.println("1. Sedentary (Little to no exercise)");
        System.out.println("2. Light (Exercise 1-3 days/week)");
        System.out.println("3. Moderate (Exercise 3-5 days/week)");
        System.out.println("4. Very Active (Exercise 6-7 days/week)");
        System.out.print("Select your activity level (1-4): ");
        int activityChoice = scanner.nextInt();
        String activityLevel = getActivityLevel(activityChoice);
        
        scanner.nextLine(); // Consume newline
        
        System.out.println("\nHealth Goals (enter numbers separated by commas, e.g., 1,3,5):");
        System.out.println("1. Weight Loss");
        System.out.println("2. Muscle Gain");
        System.out.println("3. Improve Fitness");
        System.out.println("4. More Energy");
        System.out.println("5. Better Sleep");
        System.out.println("6. Reduce Stress");
        System.out.print("Your goals: ");
        String goalsInput = scanner.nextLine();
        List<String> goals = parseGoals(goalsInput);
        
        System.out.println("\nDiet Preferences:");
        System.out.println("1. Balanced");
        System.out.println("2. Vegetarian");
        System.out.println("3. Vegan");
        System.out.println("4. Keto");
        System.out.println("5. Paleo");
        System.out.println("6. Mediterranean");
        System.out.print("Select your diet type (1-6): ");
        int dietChoice = scanner.nextInt();
        String dietType = getDietType(dietChoice);
        
        UserProfile user = new UserProfile(name, age, gender, height, weight, 
                                          activityLevel, goals, dietType);
        
        System.out.println("\n✅ Profile created successfully!");
        System.out.println("Your BMI: " + String.format("%.1f", user.calculateBMI()) + 
                          " (" + user.getBMICategory() + ")");
        
        return user;
    }
    
    private static String getActivityLevel(int choice) {
        switch (choice) {
            case 1: return "SEDENTARY";
            case 2: return "LIGHT";
            case 3: return "MODERATE";
            case 4: return "ACTIVE";
            default: return "MODERATE";
        }
    }
    
    private static List<String> parseGoals(String input) {
        List<String> goals = new ArrayList<>();
        String[] choices = input.split(",");
        
        for (String choice : choices) {
            int num = Integer.parseInt(choice.trim());
            switch (num) {
                case 1: goals.add("WEIGHT_LOSS"); break;
                case 2: goals.add("MUSCLE_GAIN"); break;
                case 3: goals.add("FITNESS"); break;
                case 4: goals.add("ENERGY"); break;
                case 5: goals.add("SLEEP"); break;
                case 6: goals.add("STRESS"); break;
            }
        }
        return goals;
    }
    
    private static String getDietType(int choice) {
        switch (choice) {
            case 1: return "BALANCED";
            case 2: return "VEGETARIAN";
            case 3: return "VEGAN";
            case 4: return "KETO";
            case 5: return "PALEO";
            case 6: return "MEDITERRANEAN";
            default: return "BALANCED";
        }
    }
    
    private static void displayRecommendations(UserProfile user, HealthRecommendations rec) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   🎯 YOUR PERSONALIZED HEALTH PLAN");
        System.out.println("=".repeat(60));
        
        System.out.println("\n[NUTRITION] RECOMMENDATIONS:");
        System.out.println("-".repeat(60));
        for (String recommendation : rec.getNutritionRecommendations()) {
            System.out.println("  * " + recommendation);
        }
        
        System.out.println("\n[EXERCISE] RECOMMENDATIONS:");
        System.out.println("-".repeat(60));
        for (String recommendation : rec.getExerciseRecommendations()) {
            System.out.println("  * " + recommendation);
        }
        
        System.out.println("\n[SLEEP] RECOMMENDATIONS:");
        System.out.println("-".repeat(60));
        for (String recommendation : rec.getSleepRecommendations()) {
            System.out.println("  * " + recommendation);
        }
        
        System.out.println("\n[WELLNESS] RECOMMENDATIONS:");
        System.out.println("-".repeat(60));
        for (String recommendation : rec.getWellnessRecommendations()) {
            System.out.println("  * " + recommendation);
        }
        
        System.out.println("\n" + "=".repeat(60));
    }
    
    private static void performDailyTracking(Scanner scanner, UserProfile user) {
        DailyTracker tracker = new DailyTracker();
        
        System.out.println("\n📊 DAILY HEALTH TRACKING");
        System.out.println("=".repeat(60));
        
        boolean continueTracking = true;
        
        while (continueTracking) {
            System.out.println("\n1. Log Water Intake");
            System.out.println("2. Log Exercise");
            System.out.println("3. Log Mood");
            System.out.println("4. View Today's Summary");
            System.out.println("5. Exit");
            System.out.print("\nSelect an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("How many glasses of water? ");
                    int glasses = scanner.nextInt();
                    tracker.addWaterIntake(glasses);
                    System.out.println("✅ Water logged! Total today: " + 
                                     tracker.getTotalWater() + " glasses");
                    break;
                    
                case 2:
                    System.out.println("\nExercise Types:");
                    System.out.println("1. Walking  2. Running  3. Cycling");
                    System.out.println("4. Swimming 5. Yoga     6. Strength Training");
                    System.out.print("Select type (1-6): ");
                    int typeChoice = scanner.nextInt();
                    
                    System.out.print("Duration (minutes): ");
                    int duration = scanner.nextInt();
                    
                    String exerciseType = getExerciseType(typeChoice);
                    Exercise exercise = new Exercise(exerciseType, duration);
                    tracker.addExercise(exercise);
                    
                    System.out.println("✅ Exercise logged! Calories burned: ~" + 
                                     exercise.getCaloriesBurned());
                    break;
                    
                case 3:
                    System.out.println("\nHow are you feeling?");
                    System.out.println("1. Great  2. Good  3. Okay");
                    System.out.println("4. Low    5. Stressed");
                    System.out.print("Select mood (1-5): ");
                    int moodChoice = scanner.nextInt();
                    String mood = getMood(moodChoice);
                    tracker.setMood(mood);
                    System.out.println("✅ Mood logged: " + mood);
                    break;
                    
                case 4:
                    tracker.displaySummary();
                    break;
                    
                case 5:
                    continueTracking = false;
                    System.out.println("\n💚 Keep up the great work! See you tomorrow!");
                    break;
                    
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private static String getExerciseType(int choice) {
        switch (choice) {
            case 1: return "Walking";
            case 2: return "Running";
            case 3: return "Cycling";
            case 4: return "Swimming";
            case 5: return "Yoga";
            case 6: return "Strength Training";
            default: return "Walking";
        }
    }
    
    private static String getMood(int choice) {
        switch (choice) {
            case 1: return "Great";
            case 2: return "Good";
            case 3: return "Okay";
            case 4: return "Low";
            case 5: return "Stressed";
            default: return "Good";
        }
    }
}
