public class Guest {
    private int guestId;
    private String fullName;
    private String email;
    private String phone;
    private String idProof;

    public Guest(int guestId, String fullName, String email, String phone, String idProof) {
        this.guestId  = guestId;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
        this.idProof  = idProof;
    }

    public int    getGuestId()  { return guestId; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email; }
    public String getPhone()    { return phone; }
    public String getIdProof()  { return idProof; }

    @Override
    public String toString() {
        return String.format("| %-5d | %-25s | %-25s | %-15s |",
            guestId, fullName,
            email != null ? email : "N/A",
            phone != null ? phone : "N/A");
    }
}
