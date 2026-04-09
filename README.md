# Quizz App
### SIT708 - Task 3.1 | Android Development

---

A multiple-choice Android Quiz Application built with Java and Android Studio.

---

##  Developer

- **Name:** Keerthana
- **Student ID:** 224719679
- **Unit:** SIT708

---

##  Implemented Features

###  Answer Selection & Visual Feedback
- Correct answer turns **green** on submission
- Incorrect selection turns **red**, correct answer turns **green** simultaneously
- All options are **disabled after submission** — answer cannot be changed

###  Real-Time Progress Tracking
- Progress bar updates dynamically as user moves through questions
- Displays current question number e.g. **"Question 3 of 7"**

###  Final Score & Session Persistence
- Results screen shows final score after completing all questions
- **Take New Quiz** returns to home screen with name already filled in
- **Finish** closes the application completely

###  Dark Mode / Light Mode Toggle
- Toggle accessible at the bottom of the quiz screen at all times
- Theme switches instantly across all screens
- Theme preference persists throughout the session
- Quiz progress is **not lost** when toggling the theme

###  Mixed Question Types
- **Single choice** — RadioButtons with hint *"Select one answer"*
- **Multiple choice** — CheckBoxes with hint *"Select all that apply"*

---

##  How to Run

1. Clone the repository
```bash
git clone https://github.com/KeerthanaVijekumar/SIT708_Task3.1C.git
```
2. Open in **Android Studio**
3. Click **Sync Now** when prompted
4. Run on an emulator or physical device (min SDK API 24)

##  Options to Run the App using emulator

### Option 1 — Using a Physical Android Device (Recommended)
1. Enable **Developer Options** on your Android phone:
   - Go to Settings → About Phone
   - Tap **Build Number** 7 times
2. Enable **USB Debugging** in Developer Options
3. Connect your phone via USB cable
4. Set USB mode to **File Transfer**
5. Open the project in Android Studio
6. Select your device from the device dropdown
7. Press the green ** Play** button

### Option 2 — Using Android Emulator
1. Go to **Tools → Device Manager**
2. Create a new virtual device (Medium Phone recommended)
3. Select API 34 or lower for better performance
4. Press ** Play** to run

> **Note on Emulator Performance:** During development, the Android 
> emulator (API 37) failed to connect within the timeout period on the 
> development machine. This is a known issue on Windows machines without 
> sufficient RAM or where Intel HAXM hardware acceleration is not fully 
> configured. As a result, a **physical Android device was used** for all 
> testing and demonstration. The app was tested and confirmed working on 
> a real Android phone connected via USB debugging. Using a physical 
> device is actually recommended for more accurate real-world testing.
---
