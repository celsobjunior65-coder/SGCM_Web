package modelo;

import java.util.Date;
import enums.StatusManutencao;
import enums.TipoManutencao;

public class Manutencao {

    private int id;
    private TipoManutencao tipo;
    private String descricaoProblema;
    private Date dataAgendamento;
    private StatusManutencao status;
    private Computador computador;

    public Manutencao() {
    }

    public Manutencao(int id, TipoManutencao tipo, String descricaoProblema,
                      Date dataAgendamento, StatusManutencao status,
                      Computador computador) {
        this.id = id;
        this.tipo = tipo;
        this.descricaoProblema = descricaoProblema;
        this.dataAgendamento = dataAgendamento;
        this.status = status;
        this.computador = computador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TipoManutencao getTipo() {
        return tipo;
    }

    public void setTipo(TipoManutencao tipo) {
        this.tipo = tipo;
    }

    public String getDescricaoProblema() {
        return descricaoProblema;
    }

    public void setDescricaoProblema(String descricaoProblema) {
        this.descricaoProblema = descricaoProblema;
    }

    public Date getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(Date dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public StatusManutencao getStatus() {
        return status;
    }

    public void setStatus(StatusManutencao status) {
        this.status = status;
    }

    public Computador getComputador() {
        return computador;
    }

    public void setComputador(Computador computador) {
        this.computador = computador;
    }

    // métodos do diagrama (protótipos)
    public void iniciar() {
        this.status = StatusManutencao.EM_ANDAMENTO;
        System.out.println("Manutenção " + id + " iniciada.");
    }

    public void concluir() {
        this.status = StatusManutencao.CONCLUIDA;
        System.out.println("Manutenção " + id + " concluída.");
    }

    @Override
    public String toString() {
        return "Manutenção " + id + " - " + tipo + " - " + status;
    }
}
