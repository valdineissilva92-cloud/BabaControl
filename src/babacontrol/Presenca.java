
package babacontrol;


public class Presenca {
    
private int id;
private Jogador jogador;
private Partida partida;
private boolean presente;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public Partida getPartida() {
        return partida;
    }

    public void setPartida(Partida partida) {
        this.partida = partida;
    }

    public boolean isPresente() {
        return presente;
    }

    public Presenca(int id, Jogador jogador, Partida partida, boolean presente) {
        this.id = id;
        this.jogador = jogador;
        this.partida = partida;
        this.presente = presente;
    }

    public void setPresente(boolean presente) {
        this.presente = presente;
    }
    
    public void registrar() {

    String sql = "INSERT INTO presenca (jogador_id, partida_id, presente) VALUES (?, ?, ?)";

    try (java.sql.Connection conexao = Conexão.conectar();
         java.sql.PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, jogador.getId());
        stmt.setInt(2, partida.getId());
        stmt.setBoolean(3, presente);

        stmt.executeUpdate();

        System.out.println("Presença registrada no banco com sucesso!");

    } catch (java.sql.SQLException e) {
        System.out.println("Erro ao registrar presença: " + e.getMessage());
    }
}
    public static java.sql.ResultSet consultar() {
    try {
        java.sql.Connection con = Conexão.conectar();

        String sql = "SELECT j.nome AS jogador, "
                + "CONCAT(p.data, ' - ', p.adversario) AS partida, "
                + "pr.presente "
                + "FROM presenca pr "
                + "INNER JOIN jogador j ON pr.jogador_id = j.id "
                + "INNER JOIN partida p ON pr.partida_id = p.id";

        java.sql.PreparedStatement stmt = con.prepareStatement(sql);

        return stmt.executeQuery();

    } catch (Exception e) {
        System.out.println("Erro ao consultar presenças: " + e.getMessage());
        return null;
    }
}
    
}
