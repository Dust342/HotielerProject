package Hotieler.Definement;

public class StaffClient {

    private String user;
    private String password;

    public StaffClient(String user, String password) {
        this.user = user;
        this.password = password;
    }
    public String getUser() {
        return user;
    }
    public String getPassword() {
        return password;
    }

    public String toString() {
        return "\n" + "Data= " + getUser() + " " + getPassword();}
}

