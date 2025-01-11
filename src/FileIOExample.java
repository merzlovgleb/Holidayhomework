import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileIOExample {


    public void writeBookList(ArrayList<Book> books, String fileName) {
        List<String> lines = new ArrayList<>();
        for (Book book : books) {
            lines.add(book.getTitle() + ";" + book.getAuthor() + ";" + book.getYear());
        }
        Path path = Paths.get(fileName);
        try {
            Files.write(path, lines);
            System.out.println("Список книг успешно записан в файл: " + fileName);
        } catch (IOException e) {
            System.err.println("Ошибка при записи списка книг в файл: " + e.getMessage());
        }
    }


    public  ArrayList<Book> readBookList(String fileName) {
        Path path = Paths.get(fileName);
        ArrayList<Book> books = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String title = parts[0];
                    String author = parts[1];
                    int year = Integer.parseInt(parts[2]);
                    books.add(new Book(title, author, year));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении списка книг из файла: " + e.getMessage());
        }
        return books;
    }

    public void writeToFile(String filename, String textToWrite) {

    }

    public String readFromFile(String filename) {
        return null;
    }
}
