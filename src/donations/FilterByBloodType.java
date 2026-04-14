package donations;

public class FilterByBloodType implements DonationFilter {
    private final String bloodType;

    public FilterByBloodType(String bloodType) {
        this.bloodType = bloodType;
    }
    public boolean filterDonation(Donation d) {
        return (d.getBloodType().equals(bloodType));
    }
}
