import java.util.*;

/**
 * SeatReservation manages the user interface for booking and freeing seats 
 * on an Airplane object based on user input.
 */
public class SeatReservation {

    public static void main(String[] args) {
        // Initialize airplane with data from file
        Airplane p1 = new Airplane("seatmap.txt");
        Scanner scan = new Scanner(System.in);
        int choice = 0;

        // Loop runs until choice is 3 (Quit)
        while (choice != 3) {
            // Show the map at the start of every loop
            System.out.println("\nCurrent Seat Map:");
            System.out.print(p1.toString());

            System.out.println("\nPlease select one of the following: ");
            System.out.println("1. Reserve a seat");
            System.out.println("2. Free a seat");
            System.out.println("3. Quit program");
            System.out.print("Selection: ");

            // Validation: Ensure input is a number
            if (!scan.hasNextInt()) {   
                System.out.println("Invalid input. Please enter a number (1-3).");
                scan.nextLine(); // Clear the bad input
                continue;       // Restart the loop
            }

            choice = scan.nextInt();
            scan.nextLine(); // Clear the newline character buffer

            try {
                if (choice == 1 || choice == 2) {
                    System.out.print("Please enter a seat number (Ex: 4A): ");
                    String num = scan.nextLine();

                if (choice == 1) {
                    if (p1.reserveSeat(num)) {
                        System.out.println("Seat " + num + " reserved successfully!");
                        } else {
                            System.out.println("Could not reserve seat " + num + " (Already taken).");
                            }
                            } else {
                                if (p1.freeSeat(num)) {
                                    System.out.println("Seat " + num + " freed successfully!");
                                    } else {
                                        System.out.println("Could not free seat " + num + " (Already empty).");
                                    }
                    }
                } else if (choice == 3) {
                    System.out.println("Saving map and exiting. Goodbye!");
                    p1.saveMap("seatmap.txt");
                } else {
                    System.out.println("Invalid selection. Please choose 1, 2, or 3.");
                }
            } catch (InvalidSeatException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scan.close();
    }
}