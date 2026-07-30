import java.util.Scanner;

public class AirIndia {

    int hours;
    double costPerHour;

    public double calculateAmount() {
        return hours * costPerHour;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AirIndia airIndia = new AirIndia();

        System.out.print("Enter hours: ");
        airIndia.hours = scanner.nextInt();

        System.out.print("Enter cost per hour: ");
        airIndia.costPerHour = scanner.nextDouble();

        double amount = airIndia.calculateAmount();

        System.out.println("Total Amount: " + amount);

        scanner.close();
    }
}