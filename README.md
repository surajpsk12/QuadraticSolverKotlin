# 📐 Quadratic Equation Solver (Kotlin)

> **An Android application built with Kotlin that solves quadratic equations (ax² + bx + c = 0). It demonstrates the use of Android Data Binding to create a responsive user interface.**

---

## 🚀 Features

-   **Coefficient Input:** Allows users to input the coefficients a, b, and c of a quadratic equation.
-   **Discriminant Calculation:** Calculates the discriminant (b² - 4ac) to determine the nature of the roots.
-   **Root Calculation:**
    -   Solves for two distinct real roots if the discriminant is positive.
    -   Solves for one real root (repeated) if the discriminant is zero.
    -   Indicates no real roots (complex roots) if the discriminant is negative.
-   **Data Binding:** Utilizes Android's Data Binding Library to link UI components with the `MyEquation` data model, updating the UI automatically.
-   **Clear Results Display:** Shows the calculated roots or the nature of the roots in a user-friendly format.
-   **Custom UI Elements:** Features custom styled input fields and buttons (based on the drawable files like `edit_text_bg.xml`, `button_bg.xml`).

---

## 🛠️ Tech Stack

-   **Language:** Kotlin
-   **UI:** XML with Android Data Binding
-   **Core Components:** Android SDK (Activities, Views)
-   **Jetpack Libraries:**
    -   Android Data Binding Library (`androidx.databinding`)
-   **UI Elements:** Likely `EditText` for inputs, `TextView` for results, and a `Button` to trigger calculation, styled with custom drawables.

---

## 📁 Project Structure (Simplified)



```
com.surajvanshsv.quadraticequationsolver/  
├── MyEquation.kt               # ViewModel/Data class handling logic and data binding
├── MainActivity.kt             # Main activity, likely setting up data binding with MyEquation
├── res/
│   ├── layout/
│   │   └── activity_main.xml   # Layout using data binding for inputs, button, and results
│   ├── drawable/               # Custom drawables for UI elements (input fields, buttons, icons)
│   └── values/                 # colors.xml, strings.xml, styles.xml
├── build.gradle.kts (Module :app) # Gradle build file with dataBinding enabled
└── AndroidManifest.xml

```




---

## ⚙️ Installation & Run

1.  **Clone this repo:**
    

```
git clone https://github.com/surajpsk12/QuadraticSolverKotlin.git
    cd QuadraticSolverKotlin
```



2.  **Open in Android Studio.**

3.  **Ensure Data Binding is enabled in your `app/build.gradle.kts` file:**
    

```kotlin
// In your app/build.gradle.kts
    android {
        // ...
        buildFeatures {
            dataBinding = true
        }
    }
```



4.  **Run the app on an emulator or physical device.**

---

## ✨ Key Concepts Demonstrated

-   **Quadratic Equation Logic:** Implementation of the mathematical formula to find roots.
-   **Android Data Binding:**
    -   Using `<layout>`, `<data>`, and `<variable>` tags in XML.
    -   Binding input fields to `ObservableField` or `@Bindable` properties in `MyEquation.kt`.
    -   Binding button clicks to methods in `MyEquation.kt` (e.g., `solveEquation`).
    -   Updating UI elements (like a `TextView` for results) reactively.
-   **Input Handling & Validation:** (Implicitly, as inputs are converted to integers. More robust validation could be a future enhancement).
-   **Custom Styling:** Use of drawable resources to customize the look and feel of UI components.

---

## ✨ Future Enhancements

-   ✅ Add input validation for non-numeric values or when 'a' is zero.
-   ✅ Display complex roots in standard form (e.g., p + qi).
-   ✅ Show the steps of the calculation.
-   ✅ Add unit tests for the equation solving logic.
-   ✅ Improve UI/UX with 
better visual feedback or animations.

---

## 🤝 Contribution

Pull requests are welcome! For major changes, please open an issue first to discuss what you would like to change or improve.

---

## 📜 License

MIT © 2024 [Suraj Kumar](https://github.com/surajpsk12)

---

## 🌐 Connect With Me

*   🔗 [LinkedIn - Suraj Kumar](https://www.linkedin.com/in/surajvansh12/)
*   💻 [GitHub - surajpsk12](https://github.com/surajpsk12)
