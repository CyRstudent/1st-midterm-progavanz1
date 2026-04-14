package donations;

public class Donation {
    private String donor;
    private String bloodType;
    private String date;

    // Constructor
    public Donation(String donor, String bloodType, String date) {
        if(donor == null || donor.isEmpty()) {
            throw new RuntimeException("Donor's name cannot be an empty string");
        }
        this.donor = donor;
        this.bloodType = bloodType;
        this.date = date;
    }

    // Getter methods
    public String getDonor() {return donor;}
    public String getBloodType() {return bloodType;}
    public String getDate() {return date;}

    // Setter methods
    public void setDonor(String donor) {this.donor = donor;}
    public void setBloodType(String bloodType) {this.bloodType = bloodType;}
    public void setDate(String date) {this.date = date;}

    public String toString() {
        return ("[" + donor + " (" + bloodType + ") at " + date + "]");
    }

    // Up to here, 1.25 points

}
