
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EventManager manager = new EventManager();

        int choice;

        do {
            System.out.println("\n===== EVENT REGISTRATION PORTAL =====");
            System.out.println("1. Add New Event");
            System.out.println("2. View Available Events");
            System.out.println("3. Register for an Event");
            System.out.println("4. View Registered Events");
            System.out.println("5. View All Events");
            System.out.println("6. Add Participant");
            System.out.println("7. View All Participants");
            System.out.println("8. Delete Event");
            System.out.println("9. Update Event");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = readInt(sc);
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Event ID: ");
                    int eventId = readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter Event Name: ");
                    String eventName = sc.nextLine();

                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Venue: ");
                    String venue = sc.nextLine();

                    System.out.print("Enter Capacity: ");
                    int capacity = readInt(sc);
                    sc.nextLine();

                    Event event = new Event(
                            eventId, eventName, date, venue, capacity
                    );

                    manager.addEvent(event);
                    break;

                case 2:
                    manager.viewAvailableEvents();
                    break;

                case 3:
                    manager.viewAvailableEvents();

                    System.out.print("Enter Participant ID: ");
                    int userId = readInt(sc);
                    sc.nextLine();

                    User user = manager.findUser(userId);

                    if (user == null) {
                        System.out.println(
                                "Participant not found! Please add participant first."
                        );
                        break;
                    }

                    System.out.print("Enter Event ID to Register: ");
                    int selectedEventId = readInt(sc);
                    sc.nextLine();

                    manager.registerForEvent(user, selectedEventId);
                    break;

                case 4:
                    System.out.print("Enter Participant ID: ");
                    int participantId = readInt(sc);
                    sc.nextLine();

                    User participant = manager.findUser(participantId);

                    if (participant == null) {
                        System.out.println("Participant not found!");
                    } else {
                        manager.viewRegisteredEvents(participant);
                    }
                    break;

                case 5:
                    manager.viewAllEvents();
                    break;

                case 6:
                    System.out.print("Enter Participant ID: ");
                    int newUserId = readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter Participant Name: ");
                    String userName = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    User newUser = new User(
                            newUserId, userName, email, phone
                    );

                    manager.addUser(newUser);
                    break;

                case 7:
                    manager.viewParticipants();
                    break;

                case 8:
                    System.out.print("Enter Event ID to Delete: ");
                    int deleteId = readInt(sc);
                    sc.nextLine();

                    manager.deleteEvent(deleteId);
                    break;

                case 9:
                    System.out.print("Enter Event ID to Update: ");
                    int updateId = readInt(sc);
                    sc.nextLine();

                    System.out.print("Enter New Event Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Date: ");
                    String newDate = sc.nextLine();

                    System.out.print("Enter New Venue: ");
                    String newVenue = sc.nextLine();

                    System.out.print("Enter New Capacity: ");
                    int newCapacity = readInt(sc);
                    sc.nextLine();

                    manager.updateEvent(
                            updateId, newName, newDate,
                            newVenue, newCapacity
                    );
                    break;

                case 10:
                    System.out.println("Thank you for using Event Registration Portal!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 10.");
            }

        } while (choice != 10);

        sc.close();
    }

    // Handles invalid integer input
    private static int readInt(Scanner sc) {

        while (!sc.hasNextInt()) {
            System.out.println(
                    "Invalid input! Please enter numbers only."
            );

            sc.next();
            System.out.print("Try again: ");
        }

        return sc.nextInt();
    }
}
