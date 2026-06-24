import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Database database = new Database();
            database.createTable();

            List<String> lines = Files.readAllLines(
                    Paths.get(System.getProperty("user.dir"), "src", "main", "resources", "c319.txt"),
                    Charset.forName("windows-1252")
            );

            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    MusicItem musicItem = MusicItem.fromLine(line);
                    database.addMusicItem(musicItem);
                }
            }

            System.out.println("Import fertig");
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
    }
}
