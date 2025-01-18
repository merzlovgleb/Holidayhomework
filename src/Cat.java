
    public class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " Meow! Meow!");
        }


        public void move() {
            System.out.println(getName() + " двигается грациозно.");
        }
    }


