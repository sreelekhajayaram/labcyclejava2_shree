/**
 * Task 19: Static method converting temperature from Celsius to Fahrenheit
 * Input: Celsius: 30
 * Expected Output: Fahrenheit = 86.0
 */
public class StaticMethodConversion {
    public static void main(String[] args) {
        System.out.println("Fahrenheit = " + TemperatureConverter.celsiusToFahrenheit(30));
    }
}

class TemperatureConverter {
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }
}
