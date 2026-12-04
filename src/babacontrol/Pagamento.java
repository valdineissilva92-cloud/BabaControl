
package babacontrol;


public class Pagamento {
private int id;
private Jogador jogador;
private String mesReferencia;
private double valor;
private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public Pagamento(int id, Jogador jogador, String mesReferencia, double valor, String status) {
        this.id = id;
        this.jogador = jogador;
        this.mesReferencia = mesReferencia;
        this.valor = valor;
        this.status = status;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(String mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public void registrar() {

    String sql = "INSERT INTO pagamento (jogador_id, mes_referencia, valor, status) VALUES (?, ?, ?, ?)";

    try (java.sql.Connection conexao = Conexão.conectar();
         java.sql.PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, jogador.getId());
        stmt.setString(2, mesReferencia);
        stmt.setDouble(3, valor);
        stmt.setString(4, status);

        stmt.executeUpdate();

        System.out.println("Pagamento registrado no banco com sucesso!");

    } catch (java.sql.SQLException e) {
        System.out.println("Erro ao registrar pagamento: " + e.getMessage());
    }
}
    public static java.sql.ResultSet consultar() {
    try {
        java.sql.Connection con = Conexão.conectar();

        String sql = "SELECT j.nome AS jogador, "
                + "pg.mes_referencia, pg.valor, pg.status "
                + "FROM pagamento pg "
                + "INNER JOIN jogador j ON pg.jogador_id = j.id";

        java.sql.PreparedStatement stmt = con.prepareStatement(sql);

        return stmt.executeQuery();

    } catch (Exception e) {
        System.out.println("Erro ao consultar pagamentos: " + e.getMessage());
        return null;
    }
}

}
