package org.example.day3;

import java.util.Arrays;

public class ConvertTemperature {
    static double[] convertTemperature(double celsius) {
        double kelvin = celsius + 273.15;
        double fahrenheit = celsius * 1.8 + 32;
        return new double[]{kelvin, fahrenheit};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(convertTemperature(36.5)));
        System.out.println(Arrays.toString(convertTemperature(122.11)));
    }
}
