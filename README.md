# 💪 SmartHealth - Healthy Lifestyle Recommendation System

A comprehensive health and wellness application that provides personalized recommendations for nutrition, exercise, sleep, and overall wellness. Available in both web-based (HTML/CSS/JavaScript) and console-based (Java) versions.

## 🌟 Features

### Web Application
- **Interactive Dashboard**: Real-time health tracking with visual feedback
- **Personalized Recommendations**: Custom health plans based on user profile
- **Daily Tracking**: Monitor water intake, exercises, and mood
- **Responsive Design**: Beautiful, modern UI that works on all devices
- **Local Storage**: Saves your data locally in the browser

### Java Application
- **User Profile Creation**: Comprehensive health profile with BMI calculation
- **Smart Recommendations**: AI-driven suggestions for:
  - 🥗 Nutrition & Diet Plans
  - 🏃 Exercise Programs
  - 😴 Sleep Optimization
  - 🧘 Wellness & Mental Health
- **Daily Health Tracking**: Log water, exercise, and mood
- **Health Score**: Calculate daily health performance

## 📋 Requirements

### Web Application
- Modern web browser (Chrome, Firefox, Safari, Edge)
- No installation required - just open `index.html`

### Java Application
- Java Development Kit (JDK) 8 or higher
- Command line terminal

## 🚀 Getting Started

### Running the Web Application

1. Open the project folder
2. Double-click `index.html` or open it in your browser
3. Start using the application:
   - Fill out your profile
   - Get personalized recommendations
   - Track your daily activities

### Running the Java Application

#### Compile All Java Files:
```bash
javac HealthRecommendationSystem.java UserProfile.java RecommendationEngine.java HealthRecommendations.java DailyTracker.java Exercise.java
```

#### Run the Application:
```bash
java HealthRecommendationSystem
```

## 📁 Project Structure

```
SmartHealth/
│
├── index.html                        # Main web page
├── style.css                         # Styling and animations
├── script.js                         # Frontend JavaScript logic
│
├── HealthRecommendationSystem.java   # Main Java application
├── UserProfile.java                  # User data and health metrics
├── RecommendationEngine.java         # Recommendation generation logic
├── HealthRecommendations.java        # Recommendation storage
├── DailyTracker.java                 # Daily health tracking
├── Exercise.java                     # Exercise data model
│
└── README.md                         # This file
```

## 💡 Usage Guide

### Web Application

#### 1. Home Section
- View feature overview
- Check quick health stats dashboard
- Track daily metrics at a glance

#### 2. Profile Section
- Enter personal information (age, height, weight, gender)
- Select activity level
- Choose health goals (weight loss, muscle gain, fitness, etc.)
- Pick dietary preferences
- Automatically calculates BMI

#### 3. Recommendations Section
- View personalized nutrition plan
- Get custom exercise program
- Learn sleep optimization techniques
- Discover wellness tips

#### 4. Tracker Section
- **Water Tracker**: Log glasses of water (goal: 8 glasses/day)
- **Exercise Logger**: Record workouts with automatic calorie calculation
- **Mood Tracker**: Track your emotional well-being

### Java Application

#### Step 1: Create Profile
Follow the prompts to enter:
- Name, age, gender
- Height (cm) and weight (kg)
- Activity level (1-4)
- Health goals (can select multiple)
- Diet preference (1-6)

#### Step 2: View Recommendations
Receive personalized recommendations for:
- Nutrition (calorie targets, macros, meal timing)
- Exercise (weekly minutes, specific workouts)
- Sleep (duration, hygiene tips)
- Wellness (stress management, mental health)

#### Step 3: Daily Tracking
Choose from menu:
1. Log water intake
2. Log exercise (type and duration)
3. Log mood
4. View daily summary (with health score)
5. Exit

## 🎯 Health Goals Supported

- **Weight Loss**: Calorie deficit plans, cardio focus
- **Muscle Gain**: Protein-rich diet, strength training
- **Improve Fitness**: Balanced cardio and strength
- **More Energy**: Nutrition timing, stable blood sugar
- **Better Sleep**: Sleep hygiene, relaxation techniques
- **Reduce Stress**: Mindfulness, work-life balance

## 🥗 Diet Types Supported

- **Balanced**: Standard healthy eating
- **Vegetarian**: Plant-based with dairy/eggs
- **Vegan**: Fully plant-based
- **Keto**: Low-carb, high-fat
- **Paleo**: Whole foods, no grains/dairy
- **Mediterranean**: Heart-healthy, olive oil based

## 📊 Health Metrics Calculated

### BMI (Body Mass Index)
```
BMI = weight(kg) / height(m)²
```

### BMR (Basal Metabolic Rate)
Using Mifflin-St Jeor Equation:
- **Men**: BMR = 10×weight + 6.25×height - 5×age + 5
- **Women**: BMR = 10×weight + 6.25×height - 5×age - 161

### TDEE (Total Daily Energy Expenditure)
```
TDEE = BMR × Activity Multiplier
```
- Sedentary: 1.2
- Light: 1.375
- Moderate: 1.55
- Very Active: 1.725

### Daily Calorie Targets
- Weight Loss: TDEE - 500 calories
- Maintenance: TDEE
- Muscle Gain: TDEE + 300 calories

## 🔥 Exercise Calorie Burn Rates

Approximate calories burned per minute:
- Walking: 4 cal/min
- Running: 10 cal/min
- Cycling: 8 cal/min
- Swimming: 11 cal/min
- Yoga: 3 cal/min
- Strength Training: 6 cal/min

## 🌈 Features Highlights

### Web Version
✅ Beautiful, animated UI with gradient backgrounds
✅ Persistent data storage (localStorage)
✅ Real-time BMI calculation
✅ Interactive water tracking with visual feedback
✅ Exercise log with calorie calculations
✅ Mood tracking with emoji interface
✅ Success notifications and modals
✅ Responsive design for mobile and desktop

### Java Version
✅ Console-based interactive menu
✅ Comprehensive health calculations
✅ Detailed, personalized recommendations
✅ Daily tracking with health score (0-100)
✅ Multiple goal and diet support
✅ Activity-based calorie adjustments
✅ BMI category classification

## 🎨 Color Scheme (Web)

- Primary: Purple gradient (#667eea to #764ba2)
- Background: Gradient with floating animations
- Cards: White with glassmorphism effect
- Text: Dark gray (#2d3748) on light backgrounds
- Accents: Vibrant purples and blues

## 📱 Browser Compatibility

- ✅ Chrome 90+
- ✅ Firefox 88+
- ✅ Safari 14+
- ✅ Edge 90+

## 🔒 Privacy & Data

### Web Version
- All data stored locally in your browser
- No server communication
- No data collection or tracking
- Clear browser data to reset

### Java Version
- All data stored in memory during session
- No persistent storage
- No external connections
- Data cleared when application closes

## 🛠️ Customization

### Modify Recommendations
Edit `RecommendationEngine.java` to adjust:
- Calorie calculations
- Exercise recommendations
- Sleep duration advice
- Wellness tips

### Adjust Calorie Calculations
Edit `Exercise.java` to modify calories per minute for different activities.

### Update UI Colors
Edit `style.css` to change color scheme:
```css
.hero-title {
    background: linear-gradient(135deg, #YOUR_COLOR_1, #YOUR_COLOR_2);
}
```

## 🤝 Contributing

Feel free to:
- Add new exercise types
- Create additional diet plans
- Enhance recommendation algorithms
- Improve UI/UX design
- Add data export features

## 📄 License

This project is open-source and available for educational purposes.

## 👨‍💻 Development

Built with:
- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Backend**: Java 8+
- **Design**: Custom CSS with animations
- **Storage**: LocalStorage API (web version)

## 🐛 Known Issues

- Web version data persists only in the same browser
- Java version doesn't save data between sessions
- Exercise calorie calculations are approximations
- BMI doesn't account for muscle mass

## 🔮 Future Enhancements

- [ ] Data export/import functionality
- [ ] Progress charts and graphs
- [ ] Meal planning with recipes
- [ ] Integration with fitness trackers
- [ ] Social features and challenges
- [ ] Mobile app versions
- [ ] Database persistence (Java version)
- [ ] User authentication
- [ ] Multi-language support

## 📞 Support

For questions or issues:
- Review the code documentation
- Check the console for errors (web version)
- Ensure Java version compatibility
- Verify all files are in the same directory

## 🎓 Educational Use

This project demonstrates:
- Object-oriented programming (Java)
- DOM manipulation (JavaScript)
- Responsive web design (CSS)
- Health metrics calculations
- User interface design
- Data persistence strategies

---

**💚 SmartHealth - Your Journey to Wellness Starts Here!**

*Remember: Small steps lead to big changes. Consult healthcare professionals for medical advice.*
