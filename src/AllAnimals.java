public class AllAnimals {
    public static void main(String[] args) {
         abstract class Dog extends Animal {
            public Dog(String name) {
                super(name);
            }


            public void makeSound() {
                System.out.println(getName() + "  Woof! Woof!");
            }
        }

         abstract class Cat extends Animal {
            public Cat(String name) {
                super(name);
            }


            public void makeSound() {
                System.out.println(getName() +" Meow! Meow!");
            }
        }

        abstract class Bird extends Animal {
            public Bird(String name) {
                super(name);
            }


            public void makeSound() {
                System.out.println(getName() + " Tweet! Tweet!`");
            }
        }

    }
}
