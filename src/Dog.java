public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " Woof! Woof!");
    }


    public void move() {
        System.out.println(getName() + " Бежит энергичнее.");
    }
}

