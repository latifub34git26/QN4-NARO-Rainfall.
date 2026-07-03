# QN4-NARO-Rainfall

An automated Java command-line analytics tool developed for the **National Agricultural Research Organization (NARO)** to monitor daily environmental sensor data deployed at the maize demonstration farm in Namulonge. 

The application aggregates daily rainfall metrics, calculates agricultural thresholds, counts high-risk wet days, and classifies seasonal conditions to alert farmers of potential dry spells or flood risks.

---

## 🚀 Features

* **Simulated IoT Data Capture:** Simulates 30 distinct daily rainfall metrics ranging from 0.0 mm up to 60.0 mm using Java's robust data generators.
* **Linear Data Processing:** Deploys a performance-efficient single-dimensional array structure to manage and maintain daily chronological historical records.
* **Automated Agronomy Metrics:** * Computes absolute total monthly rainfall volume.
    * Determines daily mean averages across the 30-day lifecycle.
    * Tracks and tallies heavy precipitation anomalies ("Wet Days").
* **Predictive Risk Classification:** Utilizes an `if-else-if` conditional hierarchy to evaluate total rainfall profiles against regional climate threat matrices.

---

## 📈 Seasonal Classification Rules

The program processes the cumulative monthly rainfall metrics to assign one of three environmental threat profiles:

| Total Rainfall Volume (mm) | Classification | Actionable Advisory |
| :--- | :--- | :--- |
| **$\le$ 300.0 mm** | `DRY` | Drought Mitigation & Supplementary Irrigation Suggested |
| **300.1 mm to 599.9 mm** | `NORMAL` | Optimal Growth Parameters; Maintain Standard Operations |
| **$\ge$ 600.0 mm** | `FLOOD-RISK` | Emergency Drainage Control & Runoff Routing Required |

---

## 🛡️ Core Rules Implemented

1.  **Wet Day Boundary:** Any day registering an accumulation strictly greater than `30.0 mm` is tracked as an active wet day threat vector.
2.  **Array Optimization:** Utilizes explicit bounds looping structures (`for`) ensuring predictable linear iteration profiles without memory leaks.

---

## 🛠️ Setup, Compilation, and Execution

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher installed on your host system.

### Configuration Steps

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/YOUR_GITHUB_USERNAME/QN4-NARO-Rainfall.git](https://github.com/YOUR_GITHUB_USERNAME/QN4-NARO-Rainfall.git)
    cd QN4-NARO-Rainfall
    ```

2.  **Compile the Program:**
    Compile the Java source file cleanly via your native terminal:
    ```bash
    javac Narorainfall.java
    ```

3.  **Run the Application:**
    Execute the compiled byte-code to observe live farm diagnostic outputs:
    ```bash
    java Narorainfall
    ```
