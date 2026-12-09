# Talan Matteson Showcase

App by **Talan Matteson**.

A Java Android portfolio with a Material You navigation drawer. Home introduces my interests, Mad Libs and Sci-Fi Name Generator bring two earlier projects into fragments, and Guess the Number tracks your current score and best round. Open **Credits** from the toolbar’s three-dot menu for game directions and sources.

[Watch the emulator demo](docs/showcase-demo.mp4) to see all four fragments and Credits.

## Run

Open the project in Android Studio with Android SDK 37. Run the `app` configuration on an Android 7.0 (API 24) or newer device or emulator. Wallpaper-based colors are available on Android 12 and newer.

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

## Assignment brief

## **📋 Overview**

This project is a "showcase" application that combines your previous work with new features. You will build a single, cohesive Android application that serves as a small portfolio of your skills. The app will be structured using a **Navigation Drawer** to move between four different **Fragments**:

1. **Home:** An "About Me" page.  
2. **Mad Libs:** A refactored version of your previous Mad Libs project.  
3. **Sci-Fi Name Generator:** A refactored version of your previous name generator project.  
4. **Guess the Number:** A new mini-game.

This assignment focuses on **Fragment management**, the **Navigation Component**, **UI/UX customization**, and implementing game logic in **Java**.

## **🚀 Core Requirements**

### **1\. Project Setup: Navigation Drawer**

* Start your project using the **"Navigation Drawer Activity"** template in Android Studio.  
* Configure the navigation graph and menu items to provide navigation to your four fragments: HomeFragment, MadLibsFragment, SciFiNameFragment, and GuessNumberFragment.

### **2\. Fragment Implementation**

#### **🏠 HomeFragment**

This fragment will serve as the "About Me" or portfolio page for your app.

* It must contain a welcoming **title**.  
* Display at least **two images** (e.g., a professional headshot, a picture of a hobby).  
* Include a brief **biography** (2-3 sentences).  
* Include a **list of your hobbies** or technical interests.  
* This page must be **custom-styled** (see UI/UX section below).

#### **🧪 MadLibsFragment & SciFiNameFragment**

You must **refactor** the Java logic from your previous Mad Libs and Sci-Fi Name Generator projects.

* **Do not simply copy/paste your old Activity code.** You must adapt the logic to run inside a Fragment class.  
* The UI for each must be defined in its own layout file (e.g., fragment\_mad\_libs.xml) and inflated in the fragment's onCreateView method.  
* All findViewById calls, Button listeners, and TextView manipulations must now be relative to the Fragment's view.  
* Don’t forget about the binding object\!…

#### **🎮 GuessNumberFragment**

This is a new mini-game. You must implement the following logic in GuessNumberFragment.java. I promise this is the last time that I know of you will see GAN.

* **Game Logic:**  
  * When the fragment loads (or a "New Game" button is pressed), the system must generate a secret random number between 1 and 100 (e.g., (int)(Math.random() \* 100\) \+ 1).  
  * The UI must have an EditText for the user's guess, a Button to submit, and TextViews to display feedback.  
* **Rules & Feedback:**  
  * The user starts with **10 strikes** (guesses).  
  * After each guess, provide feedback: "Too high\!", "Too low\!", or "You got it\!"  
  * Decrement the strike count after each incorrect guess.  
  * If strikes reach 0, display a "Game Over" message and disable the guess button until a new game is started.  
* **Scoring:**  
  * When the user guesses correctly:  
    * Award **50 points**.  
    * Award **5 points** for *each* remaining strike.  
    * Display the total score for that round.  
  * After a correct guess, the game should **automatically reset**: generate a new random number and reset strikes to 10\.  
* **UI State:** \* The UI must clearly display the remaining strikes and the user's current score.  
  * When they win or lose have the UI show pictures or do something more than just a label or toast flash up on the screen.

### **3\. Options Menu & Credits Page**

* The Navigation Drawer template includes an **Options Menu** (the 3-dot menu in the toolbar).  
* Add a "Credits" item to this menu.  
* When "Credits" is clicked, it must launch a **new Activity** (e.g., CreditsActivity).  
* This CreditsActivity must display:  
  * Your name (e.g., "App by\$\$Your Name\$\$").  
  * Clear **directions** for how to play the "Guess the Number" game.  
  * A list of **sources and URLs** used for images, code examples, etc.

### 

### **4\. UI/UX & Custom Styling**

This is a **showcase** app. The default Android theme is not acceptable. Your app must look polished and unique.

* **Colors:** You must define custom colors in res/values/colors.xml and apply them. **No default purple/teal colors.**  
* **Typography & Fonts:**  
  * Use different font sizes, styles (bold, italic), and colors to create a clear visual hierarchy.  
  * For a more unique look, import a custom font family. Create a res/font folder, add a .ttf or .otf font file, and apply it in your XML with android:fontFamily="@font/your\_font\_name".  
* **Custom Drawables (Shapes & Gradients):**  
  * All Buttons and EditText fields **must** use custom backgrounds. Do not use the default grey buttons or underlined text fields.  
  * Create new **Shape Drawables** (XML files) in the res/drawable folder.  
  * Use the \<shape\> tag with \<corners android:radius="12dp" /\> (or similar) to create **rounded edges**.  
  * Use the \<gradient\> tag inside your shape to create **gradient color backgrounds**. You can set a startColor, endColor, and angle.  
* **Visuals:**  
  * Include a custom app icon in the res/mipmap folders.  
  * Include images in your HomeFragment (e.g., ImageView).  
* **Dark Mode (Optional):** For a challenge, consider implementing a full dark mode theme (by creating a res/values-night/ directory).  
* **Customize the Navigation Header:** You must update the header of the navigation drawer (the part at the top). It cannot be left as the default "Android Studio" and "android.studio@android.com".  
  * Replace the default name and email with your own name and information.  
  * Replace the default image with an image of yourself or a custom icon.

## 

## **🏆 Bonus Challenges**

* **High Score Persistence (Up to \+10 points):**  
  * **Level 1 (+5 pts):** Use SharedPreferences to save and retrieve the high score for the "Guess the Number" game. The score must persist even if the app is closed and re-opened.  
  * **Level 2 (+10 pts):** Use a local **SQLite database** to store a list of the top 3 high scores.  
* **Credits Page WebView (+5 points):**  
  * In your CreditsActivity, make the source URLs clickable.  
  * When a URL is clicked, launch a *new* WebViewActivity that hosts a WebView to display the website *inside your app*. (Do not just launch the phone's external browser).  
* **UI Bonuses (TBD points):**  
  * Add in advanced UI features not covered in this course: animations, dark mode, splash screen, etc.

## **📦 Submission**

You will submit your project using a public GitHub repository.

1. **Create a new Public Repository** on GitHub.  
2. **Add a .gitignore file** to your project. Use the standard "Android" .gitignore template (Android Studio often adds this for you) to avoid committing build files and local settings.  
3. **Commit and Push** your entire Android Studio project to the repository.  
4. **Create/Update the README.md** file in your repository. This README.md must contain:  
   * Your name.  
   * A link to a short **video recording** (e.g., MP4, or a link to a private YouTube/Google Drive video) demonstrating all four fragments and the credits page functioning correctly.  
5. **Submit the URL** to your public GitHub repository as your assignment submission in Google Classroom.
