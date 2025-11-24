import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBD {
    public static Connection conectar() throws Exception {
        return DriverManager.getConnection("jdbc:sqlite:loja.db");
    }
}
