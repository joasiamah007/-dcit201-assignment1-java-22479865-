public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
                new Taxi("GW-4410-23", 8.0, true),
                new IntercityBus("GT-9021-24", 49, 25.0, "STC"),
                new VipBus("GE-7788-25", 36, 40.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails() + " | Fare (" + distanceKm + " km): " + v.calculateFare(distanceKm));
        }
    }
}
