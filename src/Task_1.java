import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число:");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Число отрицательное");
        }
        else if (n > 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число равно нулю");
        }
        System.out.println("\nЧисла от -n до n с использованием цикла for:");
        for (int i = -n; i <=n; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n\nЧисла от -n до n с использованием цикла while:");
        int i = -n;
        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }
    }
}