
public class Event {

    private int eventId;
    private String eventName;
    private String date;
    private String venue;
    private int capacity;
    private int registeredCount;

    // Constructor
    public Event(int eventId, String eventName, String date,
                 String venue, int capacity) {

        this.eventId = eventId;
        this.eventName = eventName;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.registeredCount = 0;
    }

    // Getters
    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredCount() {
        return registeredCount;
    }

    // Setters
    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setCapacity(int capacity) {
        if (capacity >= registeredCount && capacity > 0) {
            this.capacity = capacity;
        }
    }

    // Calculate available seats
    public int getAvailableSeats() {
        return capacity - registeredCount;
    }

    // Register a participant
    public boolean registerParticipant() {

        if (registeredCount < capacity) {
            registeredCount++;
            return true;
        }

        return false;
    }
}
