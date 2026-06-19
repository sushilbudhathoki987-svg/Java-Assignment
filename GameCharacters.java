class GameCharacter {
    String name;

    GameCharacter(String name) {
        this.name = name;
    }

    void attack() {
        System.out.println(name + " performs a basic attack.");
    }
}

class Warrior extends GameCharacter {
    private int strength;

    Warrior(String name, int strength) {
        super(name);
        this.strength = strength;
    }

    @Override
    void attack() {
        int damage = strength * 2;
        System.out.println(name + " swings a sword for " + damage + " melee damage.");
    }
}

class Archer extends GameCharacter {
    private int arrowCount;

    Archer(String name, int arrowCount) {
        super(name);
        this.arrowCount = arrowCount;
    }

    @Override
    void attack() {
        if (arrowCount <= 0) {
            System.out.println(name + " is out of arrows!");
            return;
        }
        arrowCount--;
        System.out.println(name + " fires an arrow. Arrows left: " + arrowCount);
    }
}

class Mage extends GameCharacter {
    private int mana;

    Mage(String name, int mana) {
        super(name);
        this.mana = mana;
    }

    @Override
    void attack() {
        if (mana < 10) {
            System.out.println(name + " doesn't have enough mana to cast a spell.");
            return;
        }
        mana -= 10;
        System.out.println(name + " casts a fireball. Mana left: " + mana);
    }
}

public class GameCharacters {
    public static void main(String[] args) {
        GameCharacter[] party = {
            new Warrior("Brogan", 15),
            new Archer("Lyra", 5),
            new Mage("Eldrin", 30)
        };

        for (GameCharacter character : party) {
            character.attack();
        }
    }
}
