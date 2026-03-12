public class Character extends GameObject implements Destructible {
    public Character(String name) {
        super(name);
    }

    @Override
    public void displayInfo() {
        System.out.println("[Karakter] Nama: " + name);
    }

    @Override
    public void destroyed() {
        System.out.println("Karakter " + name + " telah gugur dalam pertempuran!");
    }
}
