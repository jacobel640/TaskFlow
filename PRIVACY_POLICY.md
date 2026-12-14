# TaskFlow Privacy Policy

_Last updated: <!-- FILL IN: publication date -->_

TaskFlow ("the app") is a task management app. This policy explains which data the app handles and why.

## Using the app without an account
When you continue without an account, all your tasks and settings are stored **only on your device**.
They are not sent to us or to any third party. The only data that leaves your device is the crash
report data described in [Crash reports](#crash-reports) below. If Android backup is enabled on your device, the
app's database may be included in your personal Google device backup, under your Google account
and according to Google's terms.

## Using the app with a Google account
If you choose to sign in with Google, the app uses **Firebase Authentication** (Google) to sign you in, and
**Cloud Firestore** (Google) to back up your tasks. In that case the following data is processed:

| Data | Purpose |
|------|---------|
| Name, email address and Google account ID | Signing you in and identifying your backup |
| Task content (title, text, status, priority, dates) | Backing up and restoring your tasks across devices |

- The data is used only to provide the backup and sync feature. It is **not** sold, shared for
  advertising, or used for tracking.
- The data is encrypted in transit (HTTPS/TLS) and stored by Google Cloud in accordance with the
  [Firebase privacy and security terms](https://firebase.google.com/support/privacy).
- Only you can access your backed up tasks. The security rules of the database allow every user to
  read and write only their own tasks.

## Crash reports
The app uses **Firebase Crashlytics** (Google) to find and fix crashes. This applies to **all users**,
including those who use the app without an account. When the app crashes, the following data is sent:

| Data | Purpose |
|------|---------|
| Crash logs (the stack trace and the time of the crash) | Finding the cause of the crash |
| Diagnostics (app version, state of the app at the time of the crash) | Reproducing and fixing the crash |
| Device information (model, Android version, language, free memory and storage) | Finding crashes that happen only on some devices |
| An app instance ID (a random ID created when the app is installed) | Counting how many installations a crash affects |

- Crash reports do **not** include your tasks, your name or your email address.
- The data is used only to fix crashes and keep the app stable. It is **not** sold, shared for
  advertising, or used for tracking.
- The data is encrypted in transit and processed by Google according to the
  [Firebase privacy and security terms](https://firebase.google.com/support/privacy). Google keeps
  crash reports for 90 days.
- The app instance ID is reset when you uninstall the app or clear its data.

## Notifications
Daily reminder notifications are scheduled locally on your device. No data is sent for that purpose.

## Deleting your data
- **In the app:** Account screen → **Delete account**. This permanently deletes your account and every
  task backed up in the cloud. Tasks stored on your device remain there until you delete them or
  uninstall the app.
- **Without the app:** send a deletion request to <!-- FILL IN: contact email --> from the email address of your
  Google account, and the account and its data will be deleted within 30 days.

Signing out stops the backup. It does not delete data that was already backed up.

## Children
The app is not directed at children under 13.

## Changes
If this policy changes, the new version will be published on this page with an updated date.

## Contact
<!-- FILL IN: contact email -->
