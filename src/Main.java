import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner mine = new Scanner(System.in);

        System.out.println("Hello, this is a temperature convertor from Fahrenheit to Celsius");
        System.out.println("Write your temperature:");
        double Fahrenheit = mine.nextDouble();
        double Celsius = (Fahrenheit - 32) * 5/9;

        System.out.println("The temperature is " +Celsius);
        System.out.println("minor change");
    }
}