import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DataBaseAccess {
    private String url;
    private String username;
    private String password;

    private Connection connection;

    private static DataBaseAccess instance;
    public static DataBaseAccess getInstance() {
        if (instance == null) {
            instance = new DataBaseAccess();
        }
        return instance;
    }

    private DataBaseAccess() {
        try {
            loadProperties("db.properties");
            connect("music_db");
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void connect(String dbName) throws SQLException {
        connection = DriverManager.getConnection(this.url + dbName, username, password);
    }

    private void loadProperties(String fileName) {
        Path path = Paths.get(System.getProperty("user.dir"), "src", "main", "resources", fileName);

        try {
            InputStream inputStream = Files.newInputStream(path);
            Properties properties = new Properties();
            properties.load(inputStream);

            this.url = properties.getProperty("url");
            this.username = properties.getProperty("user");
            this.password = properties.getProperty("password");
        } catch (IOException ex) {
            System.out.println("Failed to load properties file: " + ex.getMessage());
        }
    }

    public Statement getStatement() throws SQLException {
        return connection.createStatement();
    }

}
