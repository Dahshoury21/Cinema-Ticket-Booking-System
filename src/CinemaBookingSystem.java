import java.util.Scanner;

public class CinemaBookingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] seats = new char[5][6];
        initializeSeats(seats);

        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};
        
        int choice;
        do {
            System.out.println("===== Cinema Ticket Booking System =====");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show all movies");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    bookSeat(seats, scanner);
                    break;
                case 3:
                    cancelBooking(seats, scanner);
                    break;
                case 4:
                    showMovies(movieNames);
                    break;
                case 5:
                    showStats(seats);
                    break;
                case 0:
                    System.out.println("Thank you for using the Cinema Ticket Booking System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose between 0 and 5.");
            }

        } while (choice != 0);

        scanner.close();
    }

    public static void initializeSeats(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static void displaySeats(char[][] seats) {
        System.out.println("--- Current Seat Status ('O' = Available, 'X' = Booked) ---");
        System.out.print("  ");
        for (int j = 0; j < seats[0].length; j++) {
            System.out.print((j + 1) + " ");
        }
        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }

        checkOccupancy(seats);
    }

    public static void bookSeat(char[][] seats, Scanner scanner) {
        System.out.print("Enter seat number to book ( row and seat like 12 for row 1 seat 2): ");
        int seatInput = scanner.nextInt();

        int row = seatInput / 10;
        int col = seatInput % 10;

        if (row >= 1 && row <= 5 && col >= 1 && col <= 6) {
            if (seats[row - 1][col - 1] == 'O') {
                seats[row - 1][col - 1] = 'X';
                System.out.println("Seat successfully booked!");
            } else {
                System.out.println("Seat is already booked!");
            }
        } else {
            System.out.println("Invalid Seat.");
        }
    }

    public static void cancelBooking(char[][] seats, Scanner scanner) {
        System.out.print("Enter seat number to cancel : ");
        int seatInput = scanner.nextInt();

        int row = seatInput / 10;
        int col = seatInput % 10;

        if (row >= 1 && row <= 5 && col >= 1 && col <= 6) {
            if (seats[row - 1][col - 1] == 'X') {
                seats[row - 1][col - 1] = 'O';
                System.out.println("Booking successfully cancelled!");
            } else {
                System.out.println("This seat is already available!");
            }
        } else {
            System.out.println("Invalid Seat.");
        }
    }

    public static void showMovies(String[] movieNames) {
        System.out.println("--- Available Movies ---");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }

    // 5. دالة عرض عدد المقاعد المتاحة والمحجوزة
    public static void showStats(char[][] seats) {
        int availableCount = 0;
        int bookedCount = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'O') {
                    availableCount++;
                } else if (seats[i][j] == 'X') {
                    bookedCount++;
                }
            }
        }

        System.out.println("--- Seat Statistics ---");
        System.out.println("Available Seats: " + availableCount);
        System.out.println("Booked Seats: " + bookedCount);
    }

    public static void checkOccupancy(char[][] seats) {
        int totalSeats = seats.length * seats[0].length;
        int bookedCount = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'X') {
                    bookedCount++;
                }
            }
        }

        double occupancyRate = (double) bookedCount / totalSeats;
        if (occupancyRate > 0.8) {
            System.out.println(">>> ALMOST FULL! (Occupancy exceeds 80%) <<<");
        }
    }
}