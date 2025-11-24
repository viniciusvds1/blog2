import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProdutoDAO {

    public void inserir(Produto p) throws Exception {
        Connection conn = ConexaoBD.conectar();
        String sql = "INSERT INTO produto(id, nome, preco) VALUES (?, ?, ?)";

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, p.getId());
        stmt.setString(2, p.getNome());
        stmt.setDouble(3, p.getPreco());

        stmt.executeUpdate();
        conn.close();
    }

    public void listarTodos() throws Exception {
        Connection conn = ConexaoBD.conectar();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM produto");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " - " + rs.getString("nome") + " - R$" + rs.getDouble("preco"));
        }

        conn.close();
    }
}
