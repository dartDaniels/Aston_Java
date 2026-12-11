import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileReader {
    private final Path path;

    public FileReader(Path path) {
        this.path = path;
    }

    public List<String> readLines() throws IOException {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)){
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        return lines;
    }

    public List<Student> linesToStudents(List<String> lines) {
        List<Student> students = new ArrayList<>();

        String[] studentArr = lines.toArray(new String[0]);

        for (String s : studentArr) {
            String[] studentData = s.split(";");
            String studentName = studentData[0];

            List<Book> books = new ArrayList<>();
            for (int i = 1; i < studentData.length; i++) {
                String[] bookData = studentData[i].split(",");
                books.add(new Book(
                        bookData[0],
                        bookData[1],
                        Integer.parseInt(bookData[2]),
                        Integer.parseInt(bookData[3])));
            }
            students.add(new Student(studentName, books));
        }

        return List.copyOf(students);
    }

}
