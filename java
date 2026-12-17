import java.util.Scanner;

public class WeatherMonitoring {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String city;
        double temperature;
        double humidity;
        double windSpeed;

        System.out.println("===== WEATHER MONITORING SYSTEM =====");

        System.out.print("Enter City Name: ");
        city = sc.nextLine();

        System.out.print("Enter Temperature (C): ");
        temperature = sc.nextDouble();

        System.out.print("Enter Humidity (%): ");
        humidity = sc.nextDouble();

        System.out.print("Enter Wind Speed (km/h): ");
        windSpeed = sc.nextDouble();

        System.out.println("\n===== WEATHER REPORT =====");

        System.out.println("City: " + city);
        System.out.println("Temperature: " + temperature + " C");
        System.out.println("Humidity: " + humidity + " %");
        System.out.println("Wind Speed: " + windSpeed + " km/h");

        if (temperature >= 35) {
            System.out.println("Weather: Very Hot");
        }
        else if (temperature >= 25) {
            System.out.println("Weather: Sunny");
        }
        else if (temperature >= 15) {
            System.out.println("Weather: Pleasant");
        }
        else {
            System.out.println("Weather: Cold");
        }

        if (humidity >= 80) {
            System.out.println("Humidity Status: High");
        }
        else {
            System.out.println("Humidity Status: Normal");
        }

        if (windSpeed >= 30) {
            System.out.println("Wind Status: Strong Wind");
        }
        else {
            System.out.println("Wind Status: Normal Wind");
        }

        System.out.println("==============================");

        sc.close();
    }
}
