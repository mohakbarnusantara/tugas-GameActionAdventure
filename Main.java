public class Main {
    public static void main(String[] args) {
        // Membuat objek-objek
        Character player = new Character("Akbar");
        Vehicle tank = new Vehicle("Tank Leopard");
        Monster boss = new Monster("Godzilla");

        System.out.println("=== STATUS AWAL GAME ===");
        player.displayInfo();
        tank.displayInfo();
        boss.displayInfo();

        System.out.println("\n=== DEMO POLYMORPHISM (OVERLOADING) ===");
        
        // Memanggil Overloading Versi 1
        boss.attack(player);
        System.out.println("-------------------------");

        // Memanggil Overloading Versi 2
        boss.attack(tank, 500);
        System.out.println("-------------------------");

        // Memanggil Overloading Versi 3
        boss.attack(player, "Atomic Breath");

        System.out.println("\n=== GAME SELESAI ===");
    }
}