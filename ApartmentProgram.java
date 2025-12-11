
import java.util.*;

public class ApartmentProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LinkedList<Apartment> apartmentList = new LinkedList<>();

        System.out.println("Enter apartment information. Type 'stop' to finish.\n");

        while (true) {
            System.out.print("Street Address (or 'stop'): ");
            String streetAddress = input.nextLine();

            if (streetAddress.equalsIgnoreCase("stop")) {
                break;
            }

            System.out.print("Apartment Number: ");
            String aptNumber = input.nextLine();

            System.out.print("Monthly Rent: ");
            double rent = Double.parseDouble(input.nextLine());

            System.out.print("Number of Bedrooms: ");
            int bedrooms = Integer.parseInt(input.nextLine());
            System.out.println();

            Apartment apt = new Apartment(streetAddress, aptNumber, rent, bedrooms);
            apartmentList.add(apt);
        }

        Collections.sort(apartmentList);

        System.out.println("\n---- Apartments Sorted by Rent ----");

        for (Apartment apt : apartmentList) {
            System.out.println(apt);
        }

        input.close();
    }
}

