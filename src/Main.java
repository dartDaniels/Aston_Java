import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        Path path = Path.of("src/Students.txt");
        FileReader reader = new FileReader(path);
        List<String> lines = reader.readLines();
        List<Student> students = reader.linesToStudents(lines);

        students.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .distinct()
                .sorted(Comparator.comparingInt(Book::getNumberOfPages))
                .filter(book -> book.getReleaseDate() > 2010)
                .limit(3)
                .map(Book::getReleaseDate)
                .findFirst()
                .ifPresentOrElse(
                        releaseDate -> System.out.println(releaseDate),
                                () -> System.out.println("Такой книги не найдено")
                );
    }
}
