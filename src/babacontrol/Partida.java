
package babacontrol;


public class Partida {
    
private int id;
private String data;
private String horario;
private String local;
private String adversario;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public Partida(int id, String data, String horario, String local, String adversario) {
        this.id = id;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.adversario = adversario;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getAdversario() {
        return adversario;
    }

    public void setAdversario(String adversario) {
        this.adversario = adversario;
    }
    
    public void cadastrar() {

    String sql = "INSERT INTO partida (data, horario, local, adversario) VALUES (?, ?, ?, ?)";

    try (java.sql.Connection conexao = Conexão.conectar();
         java.sql.PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setString(1, data);
        stmt.setString(2, horario);
        stmt.setString(3, local);
        stmt.setString(4, adversario);

        stmt.executeUpdate();

        System.out.println("Partida cadastrada no banco com sucesso!");

    } catch (java.sql.SQLException e) {
        System.out.println("Erro ao cadastrar partida: " + e.getMessage());
    }
}
    public static java.sql.ResultSet consultar() {
    try {
        java.sql.Connection con = Conexão.conectar();

        String sql = "SELECT * FROM partida";

        java.sql.PreparedStatement stmt = con.prepareStatement(sql);

        return stmt.executeQuery();

    } catch (Exception e) {
        System.out.println("Erro ao consultar partidas: " + e.getMessage());
        return null;
    }
}
    @Override
  public String toString() {
    return data + " - " + adversario;
}
    
}
