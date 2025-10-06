import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double gallons = 0, efficiency = 0, pricePerGallon = 0;


        boolean done = false;
        do {
            System.out.print("Enter gallons of gas in the tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine();
                if (gallons > 0) {
                    done = true;
                } else {
                    System.out.println("Gallons must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input: " + in.nextLine());
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Enter fuel efficiency (miles per gallon): ");
            if (in.hasNextDouble()) {
                efficiency = in.nextDouble();
                in.nextLine();
                if (efficiency > 0) {
                    done = true;
                } else {
                    System.out.println("Fuel efficiency must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input: " + in.nextLine());
            }
        } while (!done);


        done = false;
        do {
            System.out.print("Enter price of gas per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                in.nextLine();
                if (pricePerGallon > 0) {
                    done = true;
                } else {
                    System.out.println("Price must be greater than 0.");
                }
            } else {
                System.out.println("Invalid input: " + in.nextLine());
            }
        } while (!done);


        double costPer100Miles = (100.0 / efficiency) * pricePerGallon;
        double distanceFullTank = gallons * efficiency;

        System.out.printf("Cost to drive 100 miles: $%.2f%n", costPer100Miles);
        System.out.printf("Car can travel %.2f miles with a full tank.%n", distanceFullTank);
    }
}
