public class Vehicle extends GameObject implements Destructible {
    public Vehicle(String name) {
        super(name);
    }

    // POLYMORPHISM: Method Overriding
    @Override
    public void displayInfo() {
        System.out.println("[Kendaraan] Model: " + name);
    }

    @Override
    public void destroyed() {
        System.out.println("Kendaraan " + name + " meledak menjadi serpihan!");
    }
}