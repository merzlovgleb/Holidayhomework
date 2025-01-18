public class AllAnimalsMain {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();


        Cat cat = new Cat("Барсик");
        Dog dog = new Dog("Шарик");
        Bird bird = new Bird("Ким", 1.2);


        zoo.addAnimal(cat);
        zoo.addAnimal(dog);
        zoo.addAnimal(bird);


        zoo.printAllAnimals();


        zoo.makeAllAnimalsSound();


        zoo.removeAnimal("Шарик");


        zoo.printAllAnimals();
    }
}

