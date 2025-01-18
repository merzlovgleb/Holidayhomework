
    public class Developer extends Employee {
        public Developer(String name, double salary) {
            super(name, (int) salary);
        }

        @Override
        public void work() {
            System.out.println(name + " Разработчик занимается написанием и отладкой кода.");
        }
    }

