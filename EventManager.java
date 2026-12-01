
import java.util.ArrayList;
import java.time.LocalDate;

public class EventManager {

    private ArrayList<Event> events = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Registration> registrations = new ArrayList<>();

    // Find participant using ID
    public User findUser(int userId) {

        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }

        return null;
    }

    // Add a new event
    public void addEvent(Event event) {

        if (event.getEventId() <= 0 || event.getCapacity() <= 0 ||
                event.getEventName().trim().isEmpty() ||
                event.getDate().trim().isEmpty() ||
                event.getVenue().trim().isEmpty()) {

            System.out.println("Invalid event details!");
            return;
        }

        for (Event e : events) {
            if (e.getEventId() == event.getEventId()) {
                System.out.println("Event ID already exists!");
                return;
            }
        }

        events.add(event);
        System.out.println("Event added successfully!");
    }

    // View all events
    public void viewAllEvents() {

        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.println("\n===== ALL EVENTS =====");

        for (Event event : events) {
            System.out.println("Event ID: " + event.getEventId());
            System.out.println("Event Name: " + event.getEventName());
            System.out.println("Date: " + event.getDate());
            System.out.println("Venue: " + event.getVenue());
            System.out.println("Capacity: " + event.getCapacity());
            System.out.println("Registered: " + event.getRegisteredCount());
            System.out.println("Available Seats: " + event.getAvailableSeats());
            System.out.println("-------------------------");
        }
    }

    // View events with available seats
    public void viewAvailableEvents() {

        boolean found = false;

        System.out.println("\n===== AVAILABLE EVENTS =====");

        for (Event event : events) {

            if (event.getAvailableSeats() > 0) {

                found = true;

                System.out.println("Event ID: " + event.getEventId());
                System.out.println("Event Name: " + event.getEventName());
                System.out.println("Date: " + event.getDate());
                System.out.println("Venue: " + event.getVenue());
                System.out.println("Available Seats: " + event.getAvailableSeats());
                System.out.println("-------------------------");
            }
        }

        if (!found) {
            System.out.println("No available events found.");
        }
    }

    // Register participant for an event
    public void registerForEvent(User user, int eventId) {

        User existingUser = findUser(user.getUserId());

        if (existingUser == null) {
            System.out.println("Participant not found!");
            return;
        }

        Event selectedEvent = null;

        for (Event event : events) {
            if (event.getEventId() == eventId) {
                selectedEvent = event;
                break;
            }
        }

        if (selectedEvent == null) {
            System.out.println("Event not found!");
            return;
        }

        for (Registration registration : registrations) {

            if (registration.getUser().getUserId() == existingUser.getUserId()
                    && registration.getEvent().getEventId() == eventId) {

                System.out.println("Participant already registered for this event!");
                return;
            }
        }

        if (!selectedEvent.registerParticipant()) {
            System.out.println("Sorry! No seats available.");
            return;
        }

        int registrationId = registrations.size() + 1;

        Registration registration = new Registration(
                registrationId,
                existingUser,
                selectedEvent,
                LocalDate.now().toString()
        );

        registrations.add(registration);

        System.out.println("Registration successful!");
    }

    // View events registered by a participant
    public void viewRegisteredEvents(User user) {

        boolean found = false;

        System.out.println("\n===== REGISTERED EVENTS =====");

        for (Registration registration : registrations) {

            if (registration.getUser().getUserId() == user.getUserId()) {

                found = true;

                Event event = registration.getEvent();

                System.out.println("Registration ID: " +
                        registration.getRegistrationId());

                System.out.println("Event ID: " + event.getEventId());
                System.out.println("Event Name: " + event.getEventName());
                System.out.println("Date: " + event.getDate());
                System.out.println("Venue: " + event.getVenue());

                System.out.println("Registration Date: " +
                        registration.getRegistrationDate());

                System.out.println("-------------------------");
            }
        }

        if (!found) {
            System.out.println("No registrations found for this participant.");
        }
    }

    // Add a participant
    public void addUser(User user) {

        if (user.getUserId() <= 0 ||
                user.getUserName().trim().isEmpty() ||
                user.getEmail().trim().isEmpty() ||
                user.getPhone().trim().isEmpty()) {

            System.out.println("Invalid participant details!");
            return;
        }

        for (User existingUser : users) {

            if (existingUser.getUserId() == user.getUserId()) {
                System.out.println("Participant ID already exists!");
                return;
            }
        }

        users.add(user);

        System.out.println("Participant added successfully!");
    }

    // View all participants
    public void viewParticipants() {

        if (users.isEmpty()) {
            System.out.println("No participants found.");
            return;
        }

        System.out.println("\n===== ALL PARTICIPANTS =====");

        for (User user : users) {

            System.out.println("Participant ID: " + user.getUserId());
            System.out.println("Name: " + user.getUserName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Phone: " + user.getPhone());
            System.out.println("-------------------------");
        }
    }

    // Delete an event
    public void deleteEvent(int eventId) {

        Event selectedEvent = null;

        for (Event event : events) {

            if (event.getEventId() == eventId) {
                selectedEvent = event;
                break;
            }
        }

        if (selectedEvent == null) {
            System.out.println("Event not found!");
            return;
        }

        registrations.removeIf(
                registration ->
                        registration.getEvent().getEventId() == eventId
        );

        events.remove(selectedEvent);

        System.out.println("Event deleted successfully!");
    }

    // Update an event
    public void updateEvent(int eventId, String newName,
                            String newDate, String newVenue,
                            int newCapacity) {

        Event selectedEvent = null;

        for (Event event : events) {

            if (event.getEventId() == eventId) {
                selectedEvent = event;
                break;
            }
        }

        if (selectedEvent == null) {
            System.out.println("Event not found!");
            return;
        }

        if (newName.trim().isEmpty() ||
                newDate.trim().isEmpty() ||
                newVenue.trim().isEmpty() ||
                newCapacity <= 0) {

            System.out.println("Invalid event details!");
            return;
        }

        if (newCapacity < selectedEvent.getRegisteredCount()) {
            System.out.println(
                    "Capacity cannot be less than the number of registered participants!"
            );
            return;
        }

        selectedEvent.setEventName(newName);
        selectedEvent.setDate(newDate);
        selectedEvent.setVenue(newVenue);
        selectedEvent.setCapacity(newCapacity);

        System.out.println("Event updated successfully!");
    }
}
