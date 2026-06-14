# A206720_JIAZHU_Izwan_Project2

## Project Title

WellTrack - Project 2 Health Tracking Application

## Student Information

Name: JIA ZHU
Matric Number: A206720
Instructor: Izwan
Course: TK2323/TM2213 Mobile Programming / Mobile Application Programming

## SDG Theme

SDG 3: Good Health and Well-Being

## Project Description

WellTrack is a mobile health tracking application developed using Kotlin and Jetpack Compose. The app helps students record and monitor their daily health habits, including water intake, sleep hours, and exercise minutes.

This Project 2 version upgrades the previous app by adding local data persistence, cloud integration, live internet data, and phone sensor integration.

## Screens

The app includes eight screens:

1. Home Screen
2. Input Screen
3. Calculation Screen
4. Detail Screen
5. Summary Screen
6. API Data Screen
7. Sensor Screen
8. Cloud Community Screen

## Main Features

* Jetpack Compose user interface
* Navigation between eight screens
* ViewModel for managing app data
* Room Database for local data storage
* Firebase Firestore for cloud data upload
* REST API for online health advice
* Accelerometer sensor for phone movement data
* Summary screen to display saved health records

## Technical Components

### Room Database

Room Database is used to store health records locally on the device. The saved records can still be accessed after reopening the app.

### Firebase Firestore

Firebase Firestore is used to upload the latest Room health record to the cloud. The uploaded data is stored in the collection named `community_health_records`.

### Web API

The API Data screen connects to an external REST API and displays online health advice. This provides live internet data in the app.

### Sensor Integration

The Sensor screen uses the phone accelerometer sensor. It reads X, Y, and Z movement values and displays the movement result.

## Project 2 Requirements Completed

* Minimum 7 screens: Completed with 8 screens
* Room Database: Completed
* Firebase Firestore: Completed
* Web API: Completed
* Sensor Integration: Completed
* VSR video demonstration: Completed

## Setup Instructions

1. Open the project in Android Studio.
2. Make sure `google-services.json` is placed inside the `app` folder.
3. Make sure internet permission is added in `AndroidManifest.xml`.
4. Sync the Gradle files.
5. Run the app on an Android emulator or Android device.
6. Add a health record using the Input screen.
7. Check saved records in the Summary screen.
8. Open the API screen to load online health advice.
9. Open the Sensor screen to test accelerometer values.
10. Open the Cloud screen to upload the latest record to Firebase Firestore.

## Firebase Collection

Firestore collection name:

`community_health_records`

Example fields:

* name
* water
* sleep
* exercise
* sdg
* appName
* uploadedAt

## AI Assistance Acknowledgement

AI assistance was used to help understand errors, improve code structure, prepare explanations, and write documentation. The final application was tested and verified by the student.

## Conclusion

WellTrack Project 2 upgrades the previous mobile app into a connected, persistent, and hardware-aware application. It includes Room Database, Firebase Firestore, Web API, accelerometer sensor integration, and eight screens.
