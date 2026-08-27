package database;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class DatabaseUtils {

    public static ResultSet executeQuery(String query) {

        ResultSet result = null;

        try {

            Connection connection = DatabaseConnection.getConnection();

            Statement statement = connection.createStatement();

            result = statement.executeQuery(query);

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return result;
    }
}
