package mavenproject.src.main.java.com.mycompany.mavenproject;

public class Admin extends User {

    private String adminCode;

    public Admin(int id, String name, String username, String password, String adminCode) {
        super(id, name, username, password);
        this.adminCode = adminCode;
    }

    public String getAdminCode() {
        return adminCode;
    }

    @Override
    public String getRoleName() {
        return "Admin";
    }
}