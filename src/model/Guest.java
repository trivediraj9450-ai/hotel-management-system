package model;

public class Guest {

    private int guestId;
    private String name;
    private String phone;
    private String idProof;

    public Guest(String name, String phone, String idProof) {
        this.name = name;
        this.phone = phone;
        this.idProof = idProof;
    }

    public int getGuestId() { return guestId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getIdProof() { return idProof; }

    public void setGuestId(int guestId) { this.guestId = guestId; }
}