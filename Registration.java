
public class Registration {

    private int registrationId;
    private User user;
    private Event event;
    private String registrationDate;

    // Constructor
    public Registration(int registrationId, User user,
                        Event event, String registrationDate) {

        this.registrationId = registrationId;
        this.user = user;
        this.event = event;
        this.registrationDate = registrationDate;
    }

    // Getters
    public int getRegistrationId() {
        return registrationId;
    }

    public User getUser() {
        return user;
    }

    public Event getEvent() {
        return event;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }
}
