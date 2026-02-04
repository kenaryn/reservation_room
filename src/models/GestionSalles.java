package models;

import java.util.*;

// Visibility without explicit modifier access: private-package
enum Day {
    LU, MA, ME, JE, VE, SA, DI
}

public class GestionSalles {
    public static final int NB_SALLES = 5;

    static int[] capacites = {25, 15, 15, 20, 25};
    // `Set` is an interface, `HashSet` is a class
    private static final Set<ReservationKey> reservations = new HashSet<>();

        /* TypeScript with an array of tuples : `reversation : [string, number][] = [
           ['pomme', 3],
           ['poire', 8]
         ]`
        */

    public static void afficherMenu() {
        System.out.println("""
            1. Afficher la capacité des salles
            2. Réserver une salle
            3. Afficher les réservations
            4. Quitter
            """);
    }

    public static void choisirOption() {
        // Only 1 buffer for the entire program
        Scanner scanner = new Scanner(System.in);

        while (true) {
            afficherMenu();

            System.out.print("Choisissez une option : ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number related to an option.");
                scanner.nextLine();
                continue;
            }

            int userChoice = scanner.nextInt();
            scanner.nextLine();

            switch (userChoice) {
                case 1 -> afficherCapaciteSalles();
                case 2 -> reserverSalle(scanner);
                case 3 -> afficherReservations();
                case 4 -> quitterGestionSalles();
                default -> System.out.println("Unknown option");
            }
        }
    }

    public static void afficherCapaciteSalles() {
        for (int i = 0; i < capacites.length; i++) {
            System.out.println(" - Salle n°" + (i + 1) + " : " + capacites[i] + " places");
        }
    }

    /* The IDE raises a warning because it considers than the visibility scope of the Enum could be narrowed down
       due to its lack of use elsewhere in the program.
    */
    public static void confirmerSalle(String username, Day reservedDay, int reservedRoomNumber) {
        ReservationKey key = new ReservationKey(reservedDay, reservedRoomNumber);
        if (reservations.contains(key)) {
            System.out.println("La salle n°" + reservedRoomNumber + " est déjà reservée le " + reservedDay);
        } else {
            reservations.add(key);
            System.out.println("The reservation has been successfully registered by " + username);
        }
    }

    public static void reserverSalle(Scanner scanner) {
        System.out.print("Enter your name : ");
        String username = scanner.nextLine().trim();
        Day reservedDay;

        while (true) {
            System.out.print("Enter the day you want to reserve (LI, MA, ME, JE, VE, SA, DI) : ");
            String userInput = scanner.nextLine().trim().toUpperCase();
            try {
                reservedDay = Day.valueOf(userInput);
                break;
            } catch (IllegalArgumentException ex) {
                System.err.println("The day is incorrectly entered. Please try again.");
            }
        }

        int reservedRoomNumber;
        while (true) {
            System.out.print("Entrez le n° de salle (1 à 5) : ");
            if (scanner.hasNextInt()) {
                reservedRoomNumber = scanner.nextInt();
                if (reservedRoomNumber >= 1 && reservedRoomNumber <= NB_SALLES) {
                    break;
                }
            } else {
                scanner.nextLine();
            }
                System.err.println("Please enter a valid number");
        }
        confirmerSalle(username, reservedDay, reservedRoomNumber);
    }

    public static void afficherReservations() {
        if (reservations.isEmpty()) {
            System.out.println("There are no reservations yet.");
            return;
        }
        System.out.println("Reservations:");
        for (ReservationKey r : reservations) {
            System.out.println(" - " + r.day() + " -> Room: " + r.roomNumber());
        }
    }

    public static void quitterGestionSalles() {
        System.out.println("Fermeture de l'application.");
        System.exit(0);
    }

    private record ReservationKey(Day day, int roomNumber) {
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ReservationKey(_, int number))) return false;
            return roomNumber == number;
        }

        @Override
        public int hashCode() {
            return Objects.hash(day, roomNumber);
        }

        @Override
        public String toString() {
            return day + "-" + roomNumber;
        }
    }
}
