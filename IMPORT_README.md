FraudGuardian - Ready Android Studio project

Steps:
1. Unzip this folder.
2. Open Android Studio -> Open an existing project -> select this folder.
3. Let Gradle sync and download dependencies.
4. Connect a real Android device and Run the app (SMS & call features need real device).
5. If Gradle complains about missing Gradle wrapper JAR, Android Studio will download the Gradle distribution.

Notes:
- Min SDK is set to 26.
- Package name: com.example.fraudguardian
- Replace the placeholder icons with production-ready icons before release.
- Ensure runtime permissions (RECEIVE_SMS, READ_SMS, READ_CONTACTS, READ_PHONE_STATE, SEND_SMS) are granted during testing.
