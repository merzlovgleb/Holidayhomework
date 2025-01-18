public class EBook extends Book {
    private double fileSize; // размер файла в мегабайтах
    private String format;  // формат файла (PDF, EPUB и т.д.)

    public EBook(String title, String author, int year, double fileSize, String format) {
        super(title, author, year);
        this.fileSize = fileSize;
        this.format = format;
    }

    public void printInfo() {
        System.out.println("EBook: " + super.toString() + ", File Size: " + fileSize + "MB, Format: " + format);
    }
    public double getFileSize() {
        return fileSize;
    }

    public String getFormat() {
        return format;
    }

    @Override
    public String toString() {
        return "EBook{" +
                "title='" + getTitle() + '\'' +
                ", author='" + getAuthor() + '\'' +
                ", year=" + getYear() +
                ", fileSize=" + fileSize + " MB" +
                ", format='" + format + '\'' +
                '}';
    }
}

