package donations;

public class FilterByDate implements DonationFilter{
    private final String date;

    public FilterByDate(String date) {
        this.date = date;
    }
    public boolean filterDonation(Donation d) {
        return (d.getDate().compareTo(date) >= 0);
    }
}
