
    public class Bird extends Animal {
        private double wingSpan;

        public Bird(String name, double wingSpan) {
            super(name);
            this.wingSpan = wingSpan;
        }

        public double getWingSpan() {
            return wingSpan;
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " Tweet! Tweet!");
        }


        public void move() {
            System.out.println(getName() + " летает с размахом крыльев в" + wingSpan + " метры.");
        }
    }


