package modelo;

import java.util.Date;

public class Locacao {

    private int id;
    private Date dataInicio;
    private Date dataFimPrevista;
    private Date dataDevolucao;
    private String departamento;

    private Computador computador;
    private Usuario usuario;

    public Locacao() {
    }

    public Locacao(int id, Date dataInicio, Date dataFimPrevista, Date dataDevolucao,
                   String departamento, Computador computador, Usuario usuario) {
        this.id = id;
        this.dataInicio = dataInicio;
        this.dataFimPrevista = dataFimPrevista;
        this.dataDevolucao = dataDevolucao;
        this.departamento = departamento;
        this.computador = computador;
        this.usuario = usuario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFimPrevista() {
        return dataFimPrevista;
    }

    public void setDataFimPrevista(Date dataFimPrevista) {
        this.dataFimPrevista = dataFimPrevista;
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public Computador getComputador() {
        return computador;
    }

    public void setComputador(Computador computador) {
        this.computador = computador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // protótipo de funcionalidade
    public int calcularDiasLocados() {
        if (dataInicio == null || dataDevolucao == null) {
            return 0;
        }
        long diffMs = dataDevolucao.getTime() - dataInicio.getTime();
        long dias = diffMs / (1000 * 60 * 60 * 24);
        return (int) dias;
    }

    @Override
    public String toString() {
        return "Locação " + id + " - " + computador + " para " + usuario;
    }
}
