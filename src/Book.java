import java.util.List;
import java.util.Objects;

public class Book {
    private String name;
    private String author;
    private int numberOfPages;
    private int releaseDate;

    public Book(String name, String author, int numberOfPages, int releaseDate) {
        this.name = name;
        this.author = author;
        this.numberOfPages = numberOfPages;
        this.releaseDate = releaseDate;
    }

    public int getReleaseDate() {
        return releaseDate;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    @Override
    public String toString() {
        return name + " " + author + " " + numberOfPages + " " + releaseDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book)) {
            return false;
        }

        Book book = (Book) obj;
        if (Objects.equals(this.name, book.name) &&
                Objects.equals(this.author, book.author) &&
                numberOfPages == book.numberOfPages &&
                releaseDate == book.releaseDate
        ) return true;
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, author, numberOfPages, releaseDate);
    }
}
