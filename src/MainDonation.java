import donations.*;

public class MainDonation {
    public static void main(String[] args) {
        try {
            Donation myDonation = new Donation("", "A+", "2026-04-14");
        } catch(RuntimeException e) {
            System.out.println(e.toString());
        }

        Donation dani = new Donation("Daniel Bacheler", "0+", "2026-04-14");
        System.out.println(dani.toString());

        dani.setDate("2026-04-05");
        dani.setBloodType("B+");
        System.out.println(dani.toString());

        try {
            DirectedDonation failed = new DirectedDonation("Daniel Bacheler", "0+", "2026-04-14", "");
        } catch(RuntimeException e) {
            System.out.println(e.toString());
        }

        DirectedDonation emilia = new DirectedDonation("Emilia Bassano", "0+", "2026-04-04", "John Blow");
        System.out.println(emilia.toString());

        emilia.setReceiver("Tobias Hume");
        emilia.setBloodType("AB+");
        System.out.println(emilia.toString());
    }
}
// import required classes

// define public class MainDonation

// public method main

// try to create a new regular donation with an empty donor's name
// and print on the console the error message

// create a regular donation with values "Daniel Bacheler", "0+", "2026-04-14";

// print on the console the string representation of the newly created donation

// change the date of the donation to "2026-04-05";
// change the type of the blood to "B+";

// print on the console the string representation of the newly created donation

// try to create a new directed donation with an empty receiver's name
// and print on the console the error message

// create a directed donation with values "Emilia Bassano", "0+", "2026-04-04", "John Blow";

// print on the console the string representation of the newly created donation

// change the receiver of the donation to "Tobias Hume";
// change the type of the donation to "AB+"

// print on the console the string representation of the donation



