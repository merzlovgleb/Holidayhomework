 public class Book implements LibraryMain.Printable {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return title + ";" + author + ";" + year;
    }

    public static Book fromString(String bookString) {
        String[] parts = bookString.split(";");
        if (parts.length == 3) {
            String title = parts[0];
            String author = parts[1];
            int year = Integer.parseInt(parts[2]);
            return new Book(title, author, year) {
                @Override
                public void printInfo() {

                }
            };
        }
        return null;
    }

     @Override
     public void printInfo() {

     }
 }
