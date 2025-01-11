import java.util.Scanner;

 public class Task_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку (только латиница): ");
        String input = scanner.nextLine();


        String lowerCaseInput = input.toLowerCase();

        int vowelsCount = 0;
        int consonantsCount = 0;


        for (int i = 0; i < lowerCaseInput.length(); i++) {
            char c = lowerCaseInput.charAt(i);


            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) != -1) {

                    vowelsCount++;
                } else {

                    consonantsCount++;
                }
            }
        }

        System.out.println("Количество гласных: " + vowelsCount);
        System.out.println("Количество согласных: " + consonantsCount);

    }
}
