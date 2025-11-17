# Date Calculator 📅

I built this Android app to solve a simple problem: quickly figuring out exactly how many days are left until a specific event (or how many have passed since one). While the concept is simple, I used this project to practice clean Android architecture.

## 📱 What it does
* **Instant Calculation:** Select a date, and it immediately tells you the difference in days from "Today."
* **Smart State Saving:** If you rotate your phone or switch apps, your data doesn't disappear. I handled the Android Activity Lifecycle to ensure the result persists.
* **Auto-Save Preferences:** You can toggle a setting to remember your last calculation even after closing the app completely.

## ⚙️ Under the Hood
* **Architecture:** I used the **MVC (Model-View-Controller)** pattern. The calculation logic is completely separated from the UI code, making it easier to test and modify.
* **Tech Stack:** Java, Android SDK, ViewBinding.
* **Key Concepts:** `DatePickerDialog`, `onSaveInstanceState`, `SharedPreferences`.

## 📸 Screenshots<img width="312" height="694" alt="Picture1" src="https://github.com/user-attachments/assets/76efdd4d-a9c5-4fef-b548-b169b3c71bc2" />
<img width="671" height="378" alt="Picture2" src="https://github.com/user-attachments/assets/492f488b-bf48-4d33-a0b1-512f7b862e88" />
<img width="263" height="586" alt="Picture3" src="https://github.com/user-attachments/assets/92aa246b-87dc-4658-96c3-7424cdaf9e48" />
