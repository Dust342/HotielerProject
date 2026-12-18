package Hotieler.Definement;

public class Room {
    private String roomType;
    private double roomprice;
    private int roomnumber;

    public int getCapacity() {
        return capacity;
    }

    public int getRoomnumber() {
        return roomnumber;
    }

    public double getRoomprice() {
        return roomprice;
    }

    public String getRoomType() {
        return roomType;
    }

    private int capacity;

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public Room(String roomType, double roomprice, int roomnumber, int capacity) {
        this.roomType = roomType;
        this.roomprice = roomprice;
        this.roomnumber = roomnumber;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "\n" + "Data= " + getRoomType() + " " + getCapacity() + " " + getRoomnumber() + " " + getRoomprice();}
    }
