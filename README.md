# Darshi Robot - Autonomous Service & Gesture Robot 🤖

Darshi Robot is an advanced autonomous navigation and interactive gesture robot integrated with the **Reeman Robot Action Provider (ROS SDK)** and **Firebase Realtime Database**. This robot can navigate autonomously to specific pre-defined locations (such as the Drone Lab, Classroom, Reception, etc.) while performing human-like gestures (Namaste, Handshake, Hand waving) and interacting with users via Text-to-Speech (TTS).

---

## 🚀 Features

- **Real-time Remote Control:** Control the robot from anywhere in the world by sending integer commands (1-8) via Firebase Realtime Database.
- **Autonomous Navigation:** Seamless self-navigation to pre-mapped coordinates (PointA, PointB, etc.) using ROS (Robot Operating System) serial communication protocols.
- **Smart Gestures:** Simulates automatic hand-walking synchronization during navigation and supports interactive gestures like 'Namaste' (🙏).
- **Voice Interaction:** Integrated with the Android TextToSpeech (TTS) API to provide instant voice feedback for every action triggered.
- **Live Status Monitoring:** A dedicated background thread system that continuously tracks the robot's connectivity status (Online/Offline) and displays live battery percentage notifications.

---

## 🛠️ Tech Stack & Hardware

- **OS:** Android (Java)
- **Robot SDK:** Reeman Nerves SDK (`RobotActionProvider` via TtyS4 Serial Port)
- **Backend/Database:** Firebase Realtime Database
- **Core Components:** Android Handler Looper, TextToSpeech API, BroadcastReceiver (Battery Manager)

---

## 🎮 Firebase Control Table (Commands)

The following integer values sent to the database trigger specific actions on the robot:

| Value | Action Triggered | Robot Response / Voice Feedback |
| :--- | :--- | :--- |
| **1** | Hand Up | "Hello" |
| **2** | Reset Hands | "Thank You" |
| **3** | Navigate to Drone Lab | "Navigating to Drone Lab" + Arm Walking Simulation |
| **4** | Navigate to Classroom | "Navigating to Classroom" + Arm Walking Simulation |
| **5** | Navigate to Reception | "Navigating to Reception" + Arm Walking Simulation |
| **6** | Navigate to Robotics Lab| "Navigating to Robotics Lab" + Arm Walking Simulation |
| **7** | Charging Station | "Navigating to Charging Station" |
| **8** | **Stop / Emergency** | Stops all operations immediately, clears queues, resets hands |

---

## 📂 Project Structure Highlights

- `MainActivity.java`: The core architecture housing the Firebase database listeners, serial communication commands (`sendTtyS4`), and UI status triggers managed at the handler level.
- `startWalkingHands()`: A dynamic loop function implementing a safety mechanism to clear pending overlapping queues, ensuring a smooth alternating hand-swing animation during movement.
- `startRobotStatusChecker()`: A periodic background task (running every 3 seconds) handling hardware availability and battery optimizations.

---

## 🔧 Installation & Setup

1. Clone this repository to your local system.
2. Download your `google-services.json` file from your Firebase project console and place it in the `app/` directory.
3. Configure the Reeman Robot hardware dependencies inside your workspace.
4. Open the project in Android Studio, sync Gradle, and `Run` the application directly on the robot's integrated Android panel.
