Documentation:
Name : Mulanga 
Surname : Ramukosi 

 

 

My Card Game App – Documentation 

1. Overview 


My Card Game App is a simple and interactive Android app that I created using Kotlin and Jetpack Compose. The idea behind the app is to give users short statements and let them decide whether each one is a real life hack (true) or just a myth (false). 

Instead of just showing plain questions, I added backgrounds, animations, and even a video to make the experience more interesting and enjoyable. 



2. Purpose of the App 

The main goal of the app is to: 

-Help users think critically about everyday “life hacks” 

-Make learning fun and interactive 

-Show how a quiz-style game can be built using modern Android tools 

-It’s not just about getting answers right, but also about engaging the user. 

  



3. How the App Works 


The app is controlled using different “states”. Each state represents a screen. So instead of opening new activities, the app simply switches between screens depending on what is happening. 


The main screens are: 

  
-Welcome 

-Home 

-Question 

-Result 

-Finished 

-Review 

  

  

  

4. Screens Explanation 

  

Welcome Screen 

This is the first thing the user sees. 

There is a video playing in the background with a welcome message that fades and scales into view. After the video finishes, the app automatically moves to the home screen. 


Home Screen 

This is where the user starts the game. 

There is a “Start Game” button, and when clicked, it shows a short loading effect before moving to the questions. 

  
Question Screen 

Here the user sees one question at a time. 

They must choose between: 

-Hack (meaning true) 

-Myth (meaning false) 

Once they answer, the app checks if they are correct and moves to the result screen. 

  
Result Screen 

This screen tells the user if they were correct or wrong. 

It also gives a short message like “You got it right!” or “You got it wrong!”. 

  

From here, the user can: 
 

-Go to the next question 

-Exit the game 


Finished Screen 

  
All questions are answered, the user sees their final score. 

If they did well (3 or more correct), they get: 

“Great job” 


Otherwise: 

> “Keep practicing” 

They can then: 

  
-Restart the game 

-Review answers 

-Go back home 


Review Screen 

-This is one of the coolest parts of the app. 

-It shows all the questions in a timeline-style layout. 

  

Each question shows: 

-The statement 

-The correct answer 



With: 

-Green indicator → True 

-Red indicator → False 

-This helps users learn from what they saw. 

  

5. Key Features 

  

-Some important features in the app include: 

-Video background on the welcome screen 

-Image backgrounds on other screens  

-Animations (fade and scale effects) 

-Interactive quiz system 

-Score tracking 

-Simple navigation using state 
  

6. How the Logic Works.....

  
The questions are stored as pairs: 

-A sentence (the question) 

-A true/false answer 

  

  

The app checks the user’s choice against the correct answer: 


-If correct → score increases 

-If wrong → score stays the same 


Everything updates instantly using Compose state. 



7. What I Did Well :


-I kept the code organized and reusable 

-I used modern Android development (Jetpack Compose) 

-I added visuals and animations to improve user experience 

-I made the app simple but still engaging 

  

8. What I Can Improve 

  

If I had more time, I would: 

-Add sound effects or music 

-Store scores so users can track progress 

-Add more questions or categories

-Show what the user actually selected in the review screen 

-Add difficulty levels 

  

  
9. Conclusion 

  
Overall, this app shows how a simple idea can be turned into an interactive mobile experience. It combines learning and fun, while also demonstrating important Android development skills.

