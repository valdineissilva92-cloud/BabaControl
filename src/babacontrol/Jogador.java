
package babacontrol;
import java.sql.Connection;

public class Jogador {
    
private int id;
private String nome;
private String telefone;
private String dataNascimento;
private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public Jogador(int id, String nome, String telefone, String dataNascimento, String status)  {
       this.id = id;
       this.nome = nome;
       this.telefone = telefone;
       this.dataNascimento = dataNascimento;
       this.status = status;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void cadastrar() {

        String sql = "INSERT INTO jogador (nome, telefone, data_nascimento, status) VALUES (?, ?, ?, ?)";

   try (Connection conexao = Conexão.conectar();
     java.sql.PreparedStatement stmt = conexao.prepareStatement(
             sql,
             java.sql.Statement.RETURN_GENERATED_KEYS)) {

    stmt.setString(1, nome);
    stmt.setString(2, telefone);
    stmt.setString(3, dataNascimento);
    stmt.setString(4, status);

    stmt.executeUpdate();

    java.sql.ResultSet rs = stmt.getGeneratedKeys();

    if (rs.next()) {
        this.id = rs.getInt(1);
    }

    System.out.println("Jogador cadastrado no banco com sucesso!");

} catch (java.sql.SQLException e) {
    System.out.println("Erro ao cadastrar jogador: " + e.getMessage());
}
    }
    public static java.sql.ResultSet consultar() {
    try {
        java.sql.Connection con = Conexão.conectar();

String sql = "SELECT id, nome, telefone, data_nascimento, status FROM jogador";

        java.sql.PreparedStatement stmt = con.prepareStatement(sql);

        return stmt.executeQuery();

    } catch (Exception e) {
        System.out.println("Erro ao consultar jogadores: " + e.getMessage());
        return null;
    }
}
  public void alterar() {
    try {
        java.sql.Connection con = Conexão.conectar();

        String sql = "UPDATE jogador SET nome = ?, telefone = ?, data_nascimento = ?, status = ? WHERE id = ?";

        java.sql.PreparedStatement stmt = con.prepareStatement(sql);

        stmt.setString(1, nome);
        stmt.setString(2, telefone);
        stmt.setString(3, dataNascimento);
        stmt.setString(4, status);
        stmt.setInt(5, id);

        stmt.executeUpdate();

        stmt.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
 public void excluir() {
    try {
        java.sql.Connection con = Conexão.conectar();

        // Exclui primeiro as presenças do jogador
        String sqlPresenca = "DELETE FROM presenca WHERE jogador_id = ?";
        java.sql.PreparedStatement stmtPresenca = con.prepareStatement(sqlPresenca);
        stmtPresenca.setInt(1, id);
        stmtPresenca.executeUpdate();
        stmtPresenca.close();

        // Exclui os pagamentos do jogador
        String sqlPagamento = "DELETE FROM pagamento WHERE jogador_id = ?";
        java.sql.PreparedStatement stmtPagamento = con.prepareStatement(sqlPagamento);
        stmtPagamento.setInt(1, id);
        stmtPagamento.executeUpdate();
        stmtPagamento.close();

        // Agora exclui o jogador
        String sqlJogador = "DELETE FROM jogador WHERE id = ?";
        java.sql.PreparedStatement stmtJogador = con.prepareStatement(sqlJogador);
        stmtJogador.setInt(1, id);
        stmtJogador.executeUpdate();
        stmtJogador.close();

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    

    }
 }
 @Override
public String toString() {
    return nome;
}
}
