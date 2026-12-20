/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
import java.util.InputMismatchException;
import led.LED.LEDResistorModel;
/**
 *
 * @author Asus
 */
public class Main {

// Student: ILISAN, ZIDREK

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("             ILISAN, ZIDREK");
        System.out.println(" LED CURRENT-LIMITING RESISTOR & ARRAY DESIGNER");
        System.out.println("==============================================");

        try {

            System.out.print("Supply Voltage Vs (V): ");
            double vs = input.nextDouble();

            System.out.print("LED Forward Voltage Vf (V): ");
            double vf = input.nextDouble();

            System.out.print("Desired Current (mA): ");
            double current = input.nextDouble();

            if (!Double.isFinite(vs) || !Double.isFinite(vf)
                    || !Double.isFinite(current)
                    || vs <= 0 || vf <= 0 || current <= 0
                    || vf >= vs) {

                System.out.println("Invalid input values!");
                return;
            }

            LEDResistorMode model =
         new LEDResistorMode(vs, vf, 1, current / 1000.0);

            int maximumLEDs = (int) Math.floor((vs - 1e-9) / vf);
            int rows = Math.min(maximumLEDs, 10);

            System.out.println("\nLED ARRAY PARAMETRIC SWEEP");

            System.out.printf(
                "%-8s %-17s %-17s %-17s %-14s%n",
                "LEDs",
                "Required R (ohm)",
                "E12 R (ohm)",
                "Actual I (mA)",
                "Efficiency %"
            );

            System.out.println(
                "--------------------------------------------------------------------------"
            );

            for (int n = 1; n <= rows; n++) {

                double required =
                    model.getRequiredResistance(n);

                double standard =
                    model.getNearestE12Resistance(n);

                double actual =
                    model.getActualCurrent(n) * 1000;

                double efficiency =
                    model.getEfficiency(n);

                System.out.printf(
                    "%-8d %-17.2f %-17.2f %-17.2f %-14.2f%n",
                    n, required, standard, actual, efficiency
                );
            }

            System.out.println("\nSINGLE LED DESIGN RESULTS");

            System.out.printf(
                "Required Resistance: %.2f ohms%n",
                model.getRequiredResistance(1)
            );

            System.out.printf(
                "Nearest E12 Resistor: %.2f ohms%n",
                model.getNearestE12Resistance(1)
            );

            System.out.printf(
                "Actual Current: %.2f mA%n",
                model.getActualCurrent(1) * 1000
            );

            System.out.printf(
                "LED Voltage Efficiency: %.2f%%%n",
                model.getEfficiency(1)
            );

            System.out.printf(
                "Resistor Power: %.4f W%n",
                model.getResistorPower(1)
            );

            System.out.println(
                "\nSimulation completed for ILISAN, ZIDREK."
            );

        } catch (InputMismatchException e) {

            System.out.println("Please enter numeric values only.");

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {
            input.close();
        }
    }
}