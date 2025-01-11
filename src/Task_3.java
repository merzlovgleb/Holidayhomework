import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {

            System.out.println("\nМеню:");
            System.out.println("1. Вывести «Hello»");
            System.out.println("2. Вывести «World»");
            System.out.println("3. Вывести «Hello World»");
            System.out.println("4. Выход");
            System.out.print("Выберите пункт меню (1-4): ");

            int command = scanner.nextInt();


            switch (command) {
                case 1:
                    System.out.println("Hello");
                    break;
                case 2:
                    System.out.println("World");
                    break;
                case 3:
                    System.out.println("Hello World");
                    break;
                case 4:
                    System.out.println("Выход из программы...");
                    isRunning = false; 
                    break;
                default:
                    System.out.println("Некорректный ввод. Пожалуйста, выберите пункт от 1 до 4.");
            }
        }
    }
}
