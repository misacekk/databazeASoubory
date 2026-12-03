import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class    Main {
    public static void main(String[] args) throws SQLException, IOException {
        final String URL = "jdbc:mysql://localhost/databazeasoubory";
        final String USER = "root";
        final String PASSWORD = "";

        Path cesta = Path.of("data","students.csv");
        String obsah = Files.readString(cesta);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            System.out.println("Připojení k databázi bylo úspěšné!");

            stmt.executeUpdate("DROP TABLE IF EXISTS students");

            String createTableSQL = " CREATE TABLE IF NOT EXISTS students (\n" +
                    "    id INT AUTO_INCREMENT PRIMARY KEY,\n" +
                    "    Name VARCHAR(100) NOT NULL,\n" +
                    "    Age INT NOT NULL,\n" +
                    "    Class VARCHAR(10) NOT NULL\n" +
                    "); ";
            stmt.executeUpdate(createTableSQL);
            System.out.println("Tabulka 'auta' byla vytvořena.");

            String insertSQL = """
                    INSERT INTO students (Name, Age, Class) VALUES
                ('Jan Novak', 17, '1.A'),
                ('Petra Svobodova', 18, '2.B'),
                ('Karel Dvorak', 16, '1.A'),
                ('Lucie Hlavackova', 19, '3.C'),
                ('Tomas Zeleny', 17, '2.B'),
                ('Anna Cernochova', 16, '1.A'),
                ('Marek Stepanek', 18, '3.C'),
                ('Veronika Prochazkova', 19, '4.D');
                """;
            stmt.executeUpdate(insertSQL);
            System.out.println("Data byla vložena.\n");

        } catch (SQLException e) {
            System.err.println("Nastala chyba při práci s databází.");
            e.printStackTrace();
        }
    }
}