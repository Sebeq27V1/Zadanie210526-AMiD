public class Book {
    private String title;
    private String author;
    private int year;

    public Book(int year, String title, String author) {
        this.year = year;
        this.title = title;
        this.author = author;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
}
