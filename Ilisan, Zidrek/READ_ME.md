# ILISAN, ZIDREK
## LED Current-Limiting Resistor & Array Designer

**Course:** Programming Logic and Design (CpE and ECE)  
**Subject Area:** Basic Electronics & DC Circuit Fundamentals  
**Programming Language:** Java  
**IDE:** Apache NetBeans  
**Project Name:** `IlisanLED`  
**Package:** `ilisanled`

## Project Description

This program calculates the current-limiting resistor required for a series-connected LED circuit. It also selects the nearest E12 standard resistor and calculates the actual current, LED voltage-efficiency estimate, and resistor power.

## Formulas

### Required Resistance

\[
R = \frac{V_s - nV_f}{I_f}
\]

### Actual Current

\[
I = \frac{V_s - nV_f}{R}
\]

### LED Voltage Efficiency

\[
\text{Efficiency} = \frac{nV_f}{V_s}\times 100\%
\]

### Resistor Power

\[
P = I^2R
\]

**Where:**

- \(V_s\) = supply voltage (volts)
- \(n\) = number of LEDs connected in series
- \(V_f\) = forward voltage of one LED (volts)
- \(I_f\) = desired LED current (amperes)
- \(R\) = resistance (ohms)
- \(I\) = actual circuit current (amperes)
- \(P\) = resistor power (watts)

## Main Features

- Accepts the supply voltage, LED forward voltage, number of LEDs, and desired current.
- Calculates the required current-limiting resistance.
- Selects the nearest E12 standard resistor value.
- Calculates actual current using the selected resistor.
- Estimates LED voltage efficiency.
- Calculates resistor power dissipation.
- Performs a parametric sweep across different LED counts.
- Displays the sweep results in a formatted console table.

## OOP Implementation

The project uses separate Model and Main classes:

- **`LEDResistorModel.java`** – Contains the private circuit attributes, constructors, getters, validated setters, and LED circuit calculation methods.
- **`Main.java`** – Handles user input, menus, and formatted console output.

The implementation is intended to demonstrate encapsulation, a default constructor, a parameterized constructor, getters, validated setters, and modular computational methods.

## How to Run

1. Open Apache NetBeans.
2. Create or open a Java project named `IlisanLED`.
3. Create the package `ilisanled`.
4. Add `LEDResistorModel.java`.
5. Add `Main.java`.
6. Run `Main.java`.

## AI Assistance Disclosure

AI assistance was used for Java syntax, boilerplate code, initial class organization, and explanations of the LED circuit formulas. The student reviewed and tested the implementation and is responsible for understanding the code.

## Verification and Testing

Before submission, verify the program by:

- Testing normal and invalid input values.
- Checking that the number of LEDs and circuit values are within valid boundaries.
- Comparing formula results with hand calculations or a trusted calculator.
- Confirming that the selected E12 resistor is the nearest standard value.
- Checking the actual current, efficiency, and resistor power calculations.
- Confirming that the parametric sweep displays the expected results in an aligned table.

## Submission

Include the Java source files and this `README.md` in the GitHub repository. Submit the repository link through Google Classroom as instructed.

Be prepared to explain the class design, formulas, validation rules, and parametric sweep during the live oral defense.
