
public class Apartment implements Comparable<Apartment> {
    private String streetAddress;
    private String aptNumber;
    private double rent;
    private int bedrooms;

    public Apartment(String streetAddress, String aptNumber, double rent, int bedrooms) {
        this.streetAddress = streetAddress;
        this.aptNumber = aptNumber;
        this.rent = rent;
        this.bedrooms = bedrooms;
    }

    public double getRent() {
        return rent;
    }

    @Override
    public int compareTo(Apartment other) {
        return Double.compare(this.rent, other.rent);
    }

    @Override
    public String toString() {
        return "Address: " + streetAddress +
               ", Apt #: " + aptNumber +
               ", Rent: $" + rent +
               ", Bedrooms: " + bedrooms;
    }
}
