import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private DataBaseAccess db;

    public Database() {
        db = DataBaseAccess.getInstance();
    }

    public void createTable() throws SQLException {
        Statement statement = db.getStatement();

        statement.execute("DROP TABLE IF EXISTS " + MusicItem.class.getSimpleName() + ";");
        statement.execute(MusicItem.createDatabaseTableString());

        statement.close();
    }

    public void addMusicItem(MusicItem musicItem) throws SQLException {
        Statement statement = db.getStatement();

        musicItem.insertInto(statement);

        statement.close();
    }

}
