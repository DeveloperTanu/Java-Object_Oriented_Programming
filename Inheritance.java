//Inheritance
class Character {
    Object[] inventory;

    Character(Object[] inventory) {
        this.inventory = inventory;
    }

}

class Warrior extends Character {
    Warrior(Object[] inventory) {
        super(inventory);
    }
}

class Mage extends Character {
    Mage(Object[] inventory) {
        super(inventory);
    }
}

class Archer extends Character {
    Archer(Object[] inventory) {
        super(inventory);
    }
}

class Weapon {

    String weaponName;
    int weaponDamage;
    int weaponDurablity;
    int weaponHealth;

    Weapon(String weaponName, int weaponDamage, int weaponDurablity, int weaponHealth) {
        this.weaponName = weaponName;
        this.weaponDamage = weaponDamage;
        this.weaponDurablity = weaponDurablity;
        this.weaponHealth = weaponHealth;
    }
}

class Player extends Weapon {

    Player(String weaponName, int weaponDamage, int weaponDurablity, int weaponHealth) {
        super(weaponName, weaponDamage, weaponDurablity, weaponHealth);
    }

}

public class Inheritance {
    public static void main(String[] args) {

        Weapon ironAxe = new Weapon("Iron Axe", 75, 80, 100);

        Weapon Mace = new Weapon("Mace", 80, 75, 100);

        Weapon PlasmaGun = new Weapon("Plasma Gun", 95, 90, 100);

        Warrior warrior1 = new Warrior(args);

        warrior1.inventory = new Object[] {ironAxe, Mace, PlasmaGun};

        System.out.println();
        System.out.println("Player Type: Warrior");

        System.out.println("Weapon Name: " + ((Weapon) warrior1.inventory[0]).weaponName);
        System.out.println();

    }
}