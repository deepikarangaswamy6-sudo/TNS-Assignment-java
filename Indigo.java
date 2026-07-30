public class Indigo {

    int hours;
    double costPerHour;

    public double calculateAmount() {
        return hours * costPerHour * 8;
    }

    public static void main(String[] args) {
        Indigo indigo = new Indigo();

        indigo.hours = 5;
        indigo.costPerHour = 250.50;

        double totalAmount = indigo.calculateAmount();

        System.out.println("Hours: " + indigo.hours);
        System.out.println("Cost per hour: " + indigo.costPerHour);
        System.out.println("Total amount: " + totalAmount);
    }
}