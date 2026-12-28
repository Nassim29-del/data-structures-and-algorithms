public class ServiceDeskDemo {

    public static void main(String[] args) {
        // Everyone arrives at the same time, at minute 0
        ServiceDesk desk = new ServiceDesk();
        desk.join(new Customer("Sara", 4));
        desk.join(new Customer("Omar", 2));
        desk.join(new Customer("Lina", 6));
        desk.join(new Customer("Adam", 3));

        double average = desk.serveAll();
        System.out.println("Average wait: " + average + " min");
    }
}
