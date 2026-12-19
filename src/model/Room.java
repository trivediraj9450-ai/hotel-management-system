package model;

public class Room {

    private int roomNo;
    private String roomType;
    private double price;
    private String status;

    public Room(int roomNo, String roomType, double price, String status) {
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.price = price;
        this.status = status;
    }

    public int getRoomNo() { return roomNo; }
    public String getRoomType() { return roomType; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Room " + roomNo + " | " + roomType + " | Rs." + price + " | " + status;
    }
}
