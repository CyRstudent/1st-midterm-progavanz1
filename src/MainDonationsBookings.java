import java.util.ArrayList;

import donations.Donation;
import donations.DonationType;
import donations.DonationsBookings;
import donations.FilterByBloodType;
import donations.FilterByDate;

public class MainDonationsBookings {

    public static void main(String[] args) {
        DonationsBookings db = new DonationsBookings();

        db.bookAppointment("Richard Blackmore", "0+", "2026/04/04", null, DonationType.BLOOD);
        System.out.println("New regular blood donation added. Donor: Richard Blackmore");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24]] | Plasma/platelet donations: []}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Katherine Philips", "A-", "2026/04/24", null, DonationType.BLOOD);
        System.out.println("New regular blood donation added. Donor: Katherine Philips");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24]] | Plasma/platelet donations: []}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Penelope Aubin", "AB+", "2026/04/09", null, DonationType.BLOOD);
        System.out.println("New regular plasma donation added. Donor: Penelope Aubin");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB+) at 2026/04/09]] | Plasma/platelet donations: []}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Charles Sackville", "0+", "2026/04/11", null, DonationType.BLOOD);
        System.out.println("New regular blood donation added. Donor: Charles Sackville");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB+) at 2026/04/09], [Charles Sackville (0+) at 2026/04/11]] | Plasma/platelet donations: []}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Penelope Aubin", "AB-", "2026/04/15", "", DonationType.BLOOD);
        System.out.println("Changed date and blood type of donation of Penelope Aubin");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15], [Charles Sackville (0+) at 2026/04/11]] | Plasma/platelet donations: []}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("John Suckling", "0-", "2026/04/17", "Mary Pix", DonationType.PLASMA);
        System.out.println("New directed blood donation added. Donor: John Suckling. Receiver: Mary Pix");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15], [Charles Sackville (0+) at 2026/04/11]] | Plasma/platelet donations: [[John Suckling (0-) at 2026/04/17] for Mary Pix]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Delarivier Manley", "0+", "2026/04/07", null, DonationType.PLATELET);
        System.out.println("New regular platelets donation added. Donor: Delarivier Manley.");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15], [Charles Sackville (0+) at 2026/04/11]] | Plasma/platelet donations: [[John Suckling (0-) at 2026/04/17] for Mary Pix, [Delarivier Manley (0+) at 2026/04/07]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Charles Sackville", "0+", "2026/04/03", "", DonationType.PLASMA);
        System.out.println("New regular plasma donation added. Donor: Charles Sackville. Recevier: Andrew Marvell.\nRemoved previous regular blood donation of Charles Sackville");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15]] | Plasma/platelet donations: [[John Suckling (0-) at 2026/04/17] for Mary Pix, [Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("John Suckling", "A-", "2026/04/05", "Andrew Marvell", DonationType.PLASMA);
        System.out.println("Changed date and blood type of directed donation of John Suckling -> Mary Pix.");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15]] | Plasma/platelet donations: [[John Suckling (A-) at 2026/04/05] for Mary Pix, [Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.bookAppointment("Sarah Fyge Egerton", "AB-", "2026/04/04", "Aphra Behn", DonationType.BLOOD);
        System.out.println("New directed donation added. Donor: Sarah Fyge Egerton. Receiver: Aphra Behn");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Penelope Aubin (AB-) at 2026/04/15], [Sarah Fyge Egerton (AB-) at 2026/04/04] for Aphra Behn] | Plasma/platelet donations: [[John Suckling (A-) at 2026/04/05] for Mary Pix, [Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.removeAppointment("Penelope Aubin");
        System.out.println("Removed regular blood donation of Penelope Aubin");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Sarah Fyge Egerton (AB-) at 2026/04/04] for Aphra Behn] | Plasma/platelet donations: [[John Suckling (A-) at 2026/04/05] for Mary Pix, [Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.removeAppointment("John Suckling");
        System.out.println("Removed directed  plasma donation of John Suckling for Mary Pix");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Sarah Fyge Egerton (AB-) at 2026/04/04] for Aphra Behn] | Plasma/platelet donations: [[Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        db.removeAppointment("Mary Astell");
        System.out.println("Trying to remove unexisting donation of Mary Astell. Nothing changed");
        System.out.println("Expected result: " + "{Blood donations: [[Richard Blackmore (0+) at 2026/04/04], [Katherine Philips (A-) at 2026/04/24], [Sarah Fyge Egerton (AB-) at 2026/04/04] for Aphra Behn] | Plasma/platelet donations: [[Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]}");
        System.out.println("Actual result:   " + db.toString() + "\n");

        ArrayList<Donation> donationsAtOrAfter20260415 = db.filterDonations(new FilterByDate("2026/04/05"));
        System.out.println("Appointments at or later than 2026/04/05");
        System.out.println("Expected result: " + "[[Katherine Philips (A-) at 2026/04/24], [Delarivier Manley (0+) at 2026/04/07]]");
        System.out.println("Actual result:   " + donationsAtOrAfter20260415.toString());

        ArrayList<Donation> plasmaDonations = db.filterDonations(new FilterByBloodType("0+"));
        System.out.println("Appointments for donations of blood type 0+");
        System.out.println("Expected result: " + "[[Richard Blackmore (0+) at 2026/04/04], [Delarivier Manley (0+) at 2026/04/07], [Charles Sackville (0+) at 2026/04/03]]");
        System.out.println("Actual result:   " + plasmaDonations.toString());
    }

}
