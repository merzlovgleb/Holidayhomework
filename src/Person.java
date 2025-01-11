public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    public void increaseAge() {
        this.age++;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
       class Main {
        public static void main(String[] args) {

            Person person1 = new Person("Alice", 25);
            Person person2 = new Person("Bob", 30);
            Person person3 = new Person("Charlie", 35);
            System.out.println(person1);
            System.out.println(person2);
            System.out.println(person3);

            person1.increaseAge();
            System.out.println("После увеличения возраста person1: " + person1);

            person2.setName("Robert");
            System.out.println("После изменения имени person2: " + person2);

            person3.setAge(40);
            System.out.println("После изменения возраста person3: " + person3);
        }
    }




