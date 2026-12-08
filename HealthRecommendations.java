/**
 * HealthRecommendations Class
 * Stores categorized health recommendations
 */

import java.util.List;
import java.util.ArrayList;

public class HealthRecommendations {
    private List<String> nutritionRecommendations;
    private List<String> exerciseRecommendations;
    private List<String> sleepRecommendations;
    private List<String> wellnessRecommendations;
    
    public HealthRecommendations() {
        this.nutritionRecommendations = new ArrayList<>();
        this.exerciseRecommendations = new ArrayList<>();
        this.sleepRecommendations = new ArrayList<>();
        this.wellnessRecommendations = new ArrayList<>();
    }
    
    // Getters
    public List<String> getNutritionRecommendations() {
        return nutritionRecommendations;
    }
    
    public List<String> getExerciseRecommendations() {
        return exerciseRecommendations;
    }
    
    public List<String> getSleepRecommendations() {
        return sleepRecommendations;
    }
    
    public List<String> getWellnessRecommendations() {
        return wellnessRecommendations;
    }
    
    // Setters
    public void setNutritionRecommendations(List<String> recommendations) {
        this.nutritionRecommendations = recommendations;
    }
    
    public void setExerciseRecommendations(List<String> recommendations) {
        this.exerciseRecommendations = recommendations;
    }
    
    public void setSleepRecommendations(List<String> recommendations) {
        this.sleepRecommendations = recommendations;
    }
    
    public void setWellnessRecommendations(List<String> recommendations) {
        this.wellnessRecommendations = recommendations;
    }
    
    // Add individual recommendations
    public void addNutritionRecommendation(String recommendation) {
        this.nutritionRecommendations.add(recommendation);
    }
    
    public void addExerciseRecommendation(String recommendation) {
        this.exerciseRecommendations.add(recommendation);
    }
    
    public void addSleepRecommendation(String recommendation) {
        this.sleepRecommendations.add(recommendation);
    }
    
    public void addWellnessRecommendation(String recommendation) {
        this.wellnessRecommendations.add(recommendation);
    }
    
    /**
     * Get total count of all recommendations
     */
    public int getTotalRecommendations() {
        return nutritionRecommendations.size() + 
               exerciseRecommendations.size() + 
               sleepRecommendations.size() + 
               wellnessRecommendations.size();
    }
    
    /**
     * Check if recommendations are empty
     */
    public boolean isEmpty() {
        return getTotalRecommendations() == 0;
    }
    
    @Override
    public String toString() {
        return String.format("HealthRecommendations: Nutrition(%d), Exercise(%d), Sleep(%d), Wellness(%d)",
                           nutritionRecommendations.size(),
                           exerciseRecommendations.size(),
                           sleepRecommendations.size(),
                           wellnessRecommendations.size());
    }
}
