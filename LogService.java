import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LogService {

    private List<String> entries = new ArrayList<>();

    public void add(String message) {
        entries.add(message);
    }

    public void export(String filename) {
        try (FileWriter fw = new FileWriter(filename)) {
            for (String s : entries) {
                fw.write(s + System.lineSeparator());
            }
        } catch (IOException ex) {
            System.out.println("Log export error: " + ex.getMessage());
        }
    }
}
