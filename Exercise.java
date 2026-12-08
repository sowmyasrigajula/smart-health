/**
 * Exercise Class
 * Represents a single exercise session
 */

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Exercise {
    private String type;
    private int duration; // in minutes
    private int caloriesBurned;
    private LocalTime time;
    
    // Calories burned per minute for different exercises (approximate)
    private static final int WALKING_CAL_PER_MIN = 4;
    private static final int RUNNING_CAL_PER_MIN = 10;
    private static final int CYCLING_CAL_PER_MIN = 8;
    private static final int SWIMMING_CAL_PER_MIN = 11;
    private static final int YOGA_CAL_PER_MIN = 3;
    private static final int STRENGTH_CAL_PER_MIN = 6;
    
    public Exercise(String type, int duration) {
        this.type = type;
        this.duration = duration;
        this.time = LocalTime.now();
        this.caloriesBurned = calculateCalories(type, duration);
    }
    
    public Exercise(String type, int duration, LocalTime time) {
        this.type = type;
        this.duration = duration;
        this.time = time;
        this.caloriesBurned = calculateCalories(type, duration);
    }
    
    /**
     * Calculate calories burned based on exercise type and duration
     */
    private int calculateCalories(String type, int duration) {
        int calPerMin;
        
        switch (type.toLowerCase()) {
            case "walking":
                calPerMin = WALKING_CAL_PER_MIN;
                break;
            case "running":
                calPerMin = RUNNING_CAL_PER_MIN;
                break;
            case "cycling":
                calPerMin = CYCLING_CAL_PER_MIN;
                break;
            case "swimming":
                calPerMin = SWIMMING_CAL_PER_MIN;
                break;
            case "yoga":
                calPerMin = YOGA_CAL_PER_MIN;
                break;
            case "strength training":
                calPerMin = STRENGTH_CAL_PER_MIN;
                break;
            default:
                calPerMin = 5; // Default average
        }
        
        return calPerMin * duration;
    }
    
    // Getters
    public String getType() {
        return type;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public int getCaloriesBurned() {
        return caloriesBurned;
    }
    
    public LocalTime getTime() {
        return time;
    }
    
    public String getFormattedTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");
        return time.format(formatter);
    }
    
    // Setters
    public void setDuration(int duration) {
        this.duration = duration;
        this.caloriesBurned = calculateCalories(this.type, duration);
    }
    
    /**
     * Get exercise intensity level
     */
    public String getIntensity() {
        int calPerMin = caloriesBurned / duration;
        
        if (calPerMin >= 10) {
            return "High";
        } else if (calPerMin >= 6) {
            return "Moderate";
        } else {
            return "Low";
        }
    }
    
    /**
     * Check if exercise meets minimum duration recommendation (30 minutes)
     */
    public boolean meetsMinimumDuration() {
        return duration >= 30;
    }
    
    @Override
    public String toString() {
        return String.format("%s: %d minutes, ~%d calories burned at %s", 
                           type, duration, caloriesBurned, getFormattedTime());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Exercise exercise = (Exercise) obj;
        return duration == exercise.duration &&
               type.equals(exercise.type) &&
               time.equals(exercise.time);
    }
    
    @Override
    public int hashCode() {
        int result = type.hashCode();
        result = 31 * result + duration;
        result = 31 * result + time.hashCode();
        return result;
    }
}
