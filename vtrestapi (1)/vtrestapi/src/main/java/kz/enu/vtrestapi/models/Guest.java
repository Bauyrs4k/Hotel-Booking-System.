package kz.enu.vtrestapi.models;

public class Guest {

    private int id;
    private String fullname;
    private String phone;

    public Guest() {}

    public Guest(int id, String fullname, String phone) {
        this.id = id;
        this.fullname = fullname;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getFullname() { return fullname; }
    public String getPhone() { return phone; }

    public void setId(int id) { this.id = id; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public void setPhone(String phone) { this.phone = phone; }
}