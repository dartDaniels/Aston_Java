import java.util.List;
import java.util.Objects;

public class Student {
    private String name;
    private final List<Book> books;

    public Student(String name, List<Book> books) {
        this.name = name;

        Objects.requireNonNull(books, "List of books must be");
        if (books.size() < 5) {
            throw new IllegalArgumentException("Student must have more then 5 books");
        }

        this.books = List.copyOf(books);
    }

    public List<Book> getBooks() {
        return List.copyOf(books);
    }

    @Override
    public String toString() {
        return "Student {" + name + "}, " + books;
    }
}
