package donations;

public class DirectedDonation extends Donation{
    private String receiver;

    public DirectedDonation(String donor, String bloodType, String date, String receiver) {
        super(donor, bloodType, date);
        if(receiver == null || receiver.isEmpty()) {
            throw new RuntimeException("receiver's name cannot be empty");
        }
        this.receiver = receiver;
    }

    public String getReceiver() {return receiver;}
    public void setReceiver(String receiver) {this.receiver = receiver;}
    public String toString() {
        return (super.toString() + " for " + receiver);
    }
    // Up to here, 0.75 points
}
