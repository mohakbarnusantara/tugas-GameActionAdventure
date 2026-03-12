public class Monster extends GameObject {
    public Monster(String name) {
        super(name);
    }

    @Override
    public void displayInfo() {
        System.out.println("[Monster] Spesies: " + name);
    }

    // POLYMORPHISM: Method Overloading (Versi 1: Serangan Biasa)
    public void attack(Destructible target) {
        System.out.println(this.name + " menyerang dengan cakaran!");
        target.destroyed();
    }

    // POLYMORPHISM: Method Overloading (Versi 2: Serangan dengan Damage)
    public void attack(Destructible target, int damage) {
        System.out.println(this.name + " menyerang dengan kekuatan " + damage + " poin!");
        target.destroyed();
    }

    // POLYMORPHISM: Method Overloading (Versi 3: Serangan dengan Skill)
    public void attack(Destructible target, String skillName) {
        System.out.println(this.name + " melepaskan jurus: " + skillName + "!");
        target.destroyed();
    }
}