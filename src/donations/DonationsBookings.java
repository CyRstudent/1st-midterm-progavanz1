package donations;
import java.util.ArrayList;

public class DonationsBookings {
    private final ArrayList<Donation> bloodBased;
    private final ArrayList<Donation> otherBased;

    public DonationsBookings() {
        bloodBased = new ArrayList<Donation>();
        otherBased = new ArrayList<Donation>();
    }

    private static int findDonor(String donor, ArrayList<Donation> ad) {
        int i = 0;
        boolean found = false;

        while(i < ad.size() && !found) {
            found = (ad.get(i).getDonor().equals(donor));
            if(!found) i++;
        }
        if(!found) i = -1;
        return i;
    }

    public void bookAppointment(String donor, String bloodType, String date, String receiver, DonationType dType) {
        Donation temp;
        if(receiver == null || receiver.isEmpty()) {
            temp = new Donation(donor, bloodType, date);
        } else {
            temp = new DirectedDonation(donor, bloodType, date, receiver);
        }
        /**
         * Conditions
         * If receiver is null or empty, it is a directed donation & viceversa.
         * If dType is blood:
         * - If there exists a plasma / platelet donation already, nothing is done
         * - Else if there exists a blood donation, update date and type
         * - Else, ust create a new object and pass it onto the corresponding list
         * Else:
         * - If there exists a blood donation, remove the appointment
         * - Else if there exists a non-blood donation, update date and type
         * - Else, create a new object and pass it onto the corresponding list
         */
        if(dType == DonationType.BLOOD && findDonor(donor, otherBased) == -1) {
            int i = findDonor(donor, bloodBased);
            if(i != -1) {
                Donation a = bloodBased.get(i);
                a.setDate(date);
                a.setBloodType(bloodType);
                bloodBased.set(i, a);
            } else {
                bloodBased.add(temp);
            }
        } else if(dType != DonationType.BLOOD) {
            int i = findDonor(donor, bloodBased);
            if(i != -1) {
                bloodBased.remove(i);
            }
            i = findDonor(donor, otherBased);
            if(i != -1) {
                Donation a = otherBased.get(i);
                a.setDate(date);
                a.setBloodType(bloodType);
                otherBased.set(i, a);
            } else {
                otherBased.add(temp);
            }
        }
    }

    public void removeAppointment(String donor) {
        int i = findDonor(donor, bloodBased);
        if(i == -1) {
            i = findDonor(donor, otherBased);
            if(i != -1) otherBased.remove(i);
        } else {
            bloodBased.remove(i);
        }
    }

    public String toString() {
        return ("{Blood donations: " + bloodBased.toString() +
                " | Plasma/platelet donations: " + otherBased.toString() + "}");
    }

    public ArrayList<Donation> filterDonations(DonationFilter f) {
        ArrayList<Donation> res = new ArrayList<Donation>();
        for(Donation a : bloodBased) {
            if(f.filterDonation(a)) res.add(a);
        }
        for(Donation a : otherBased) {
            if(f.filterDonation(a)) res.add(a);
        }
        return res;
    }
}
