
public class User {

    private int userId;
    private String userName;
    private String email;
    private String phone;

    // Constructor
    public User(int userId, String userName, String email, String phone) {

        this.userId = userId;
        this.userName = userName;
        this.email = email;
        this.phone = phone;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
