import java.util.ArrayList;

public class Zoo {
    private ArrayList<Animal> animals;

    public Zoo() {
        this.animals = new ArrayList<>();
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println(animal.getName() + " был добавлен в зоопарк.");
    }

    public void removeAnimal(String name) {
        animals.removeIf(animal -> animal.getName().equals(name));
        System.out.println(name + " был удален из зоопарка.");
    }

    public void printAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("В зоопарке нет животных.");
        } else {
            System.out.println("Животные в зоопарке:");
            for (Animal animal : animals) {
                System.out.println("- " + animal.getName());
            }
        }
    }

    public void makeAllAnimalsSound() {
        System.out.println("Все животные издают звуки:");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}
