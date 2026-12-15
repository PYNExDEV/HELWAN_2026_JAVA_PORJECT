package mavenproject.src.main.java.com.mycompany.mavenproject;

public class Staff extends User {

    private String counterCode;

    public Staff(int id, String name, String username, String password, String counterCode) {
        super(id, name, username, password);
        this.counterCode = counterCode;
    }

    public String getCounterCode() {
        return counterCode;
    }

    @Override
    public String getRoleName() {
        return "Staff";
    }
}