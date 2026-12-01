public class Admin {


private int adminId;
private String adminName;
private String email;



public Admin(int adminId, String adminName, String email) {

    this.adminId = adminId;
    this.adminName = adminName;
    this.email = email;

}

public int getAdminId() {
    return adminId;
}

public String getAdminName() {
    return adminName;
}

public String getEmail() {
    return email;
}
}
