package Converter;

import java.util.Scanner;

public class TempConverter {

    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double fahrenheitToKelvin(double f) {
        return (f - 32) * 5 / 9 + 273.15;
    }

    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    public static double kelvinToFahrenheit(double k) {
        return (k - 273.15) * 9 / 5 + 32;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Temperature Converter");
        System.out.println("Enter source scale (Celsius, Fahrenheit, Kelvin): ");
        String source = sc.nextLine().toLowerCase();

        System.out.println("Enter target scale (Celsius, Fahrenheit, Kelvin): ");
        String target = sc.nextLine().toLowerCase();

        System.out.println("Enter temperature value: ");
        double value = sc.nextDouble();
        double result = 0.0;

        switch (source) {
            case "celsius":
                result = target.equals("fahrenheit") ? celsiusToFahrenheit(value) :
                         target.equals("kelvin") ? celsiusToKelvin(value) : value;
                break;

            case "fahrenheit":
                result = target.equals("celsius") ? fahrenheitToCelsius(value) :
                         target.equals("kelvin") ? fahrenheitToKelvin(value) : value;
                break;

            case "kelvin":
                result = target.equals("celsius") ? kelvinToCelsius(value) :
                         target.equals("fahrenheit") ? kelvinToFahrenheit(value) : value;
                break;

            default:
                System.out.println("Invalid source scale.");
                return;
        }

        System.out.printf("%.2f %s is %.2f %s\n", value, source, result, target);
    }
}
