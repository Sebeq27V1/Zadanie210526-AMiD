import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book s) { books.add(s); }
    public List<Book> getAll() { return books; }
    public void removeBook(int index) { books.remove(index); }
}
