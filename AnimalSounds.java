class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void makeSound() {
        System.out.println(name + " makes a generic animal sound.");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Woof woof!");
    }
}

class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}

class Cow extends Animal {
    Cow(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(name + " says: Moo!");
    }
}

public class AnimalSounds {
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("Rex"),
            new Cat("Whiskers"),
            new Cow("Bessie")
        };

        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}
