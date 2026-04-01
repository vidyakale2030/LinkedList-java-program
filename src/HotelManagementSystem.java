import java.util.Scanner;

public class HotelManagementSystem {
    static void main(String[] args) {

                Scanner sc = new Scanner(System.in);

                int[] roomNumbers = {101, 102, 103};
                String[] roomTypes = {"Standard", "Deluxe", "Suite"};
                boolean[] isBooked = {false, false, false};

                int choice;

                do {
                    System.out.println("\n===== HOTEL MENU =====");
                    System.out.println("1. View Rooms");
                    System.out.println("2. Book Room");
                    System.out.println("3. Cancel Booking");
                    System.out.println("4. Exit");
                    System.out.print("Enter choice: ");
                    choice = sc.nextInt();

                    switch (choice) {

                        case 1:
                            System.out.println("\n--- Room List ---");
                            for (int i = 0; i < roomNumbers.length; i++) {
                                System.out.println("Room No: " + roomNumbers[i] +
                                        " | Type: " + roomTypes[i] +
                                        " | Status: " + (isBooked[i] ? "Booked" : "Available"));
                            }
                            break;

                        case 2:
                            System.out.print("Enter room number to book: ");
                            int book = sc.nextInt();

                            boolean foundBook = false;
                            for (int i = 0; i < roomNumbers.length; i++) {
                                if (roomNumbers[i] == book) {
                                    foundBook = true;
                                    if (!isBooked[i]) {
                                        isBooked[i] = true;
                                        System.out.println("Room booked successfully!");
                                    } else {
                                        System.out.println("Room already booked!");
                                    }
                                }
                            }
                            if (!foundBook) {
                                System.out.println("Room not found!");
                            }
                            break;

                        case 3:
                            System.out.print("Enter room number to cancel: ");
                            int cancel = sc.nextInt();

                            boolean foundCancel = false;
                            for (int i = 0; i < roomNumbers.length; i++) {
                                if (roomNumbers[i] == cancel) {
                                    foundCancel = true;
                                    if (isBooked[i]) {
                                        isBooked[i] = false;
                                        System.out.println("Booking cancelled!");
                                    } else {
                                        System.out.println("Room is not booked!");
                                    }
                                }
                            }
                            if (!foundCancel) {
                                System.out.println("Room not found!");
                            }
                            break;

                        case 4:
                            System.out.println("Thank you!");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }

                } while (choice != 4);
            }
        }

