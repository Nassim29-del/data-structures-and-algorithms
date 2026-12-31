/** A customer and the number of minutes their service takes. */
public class Customer {

    private final String name;
    private final int serviceMinutes;

    public Customer(String name, int serviceMinutes) {
        this.name = name;
        this.serviceMinutes = serviceMinutes;
    }

    public String getName() {
        return name;
    }

    public int getServiceMinutes() {
        return serviceMinutes;
    }
}
