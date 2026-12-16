package Hotieler.Definement;

public class CompanyClient {

    private static String user;
    private static String password;
    private double balance;
    private String roomownership;
    public CompanyClient(String user, String password, double balance, String roomownership) {
        this.user = user;
        this.password = password;
        this.balance = balance;
        this.roomownership = roomownership;
    }
    public static String getUser() {
        return user;
    }
    public static String getPassword() {
        return password;
    }
    public String getRoomownership() {
        return roomownership;
    }
    public void setRoomownership(String roomownership) {
        this.roomownership = roomownership;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
}