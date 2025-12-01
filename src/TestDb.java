import java.sql.Connection;
import java.sql.DriverManager;

public class TestDb {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/myBase";
        String user = "postgres";
        String password = "mahefarison";

        try {
            Connection c = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion OK !");
        } catch (Exception e) {
            System.out.println("Connexion échouée :");
            e.printStackTrace();
        }
    }
}
