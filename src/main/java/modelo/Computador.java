package modelo;

public class Computador {

    private int idComputador;
    private String patrimonio;
    private String marca;
    private String modelo;
    private String setor;
    private String status;
    private String numeroSerie; // Adicionamos esta linha

    // GETTERS E SETTERS
    public int getIdComputador() { return idComputador; }
    public void setIdComputador(int idComputador) { this.idComputador = idComputador; }

    public String getPatrimonio() { return patrimonio; }
    public void setPatrimonio(String patrimonio) { this.patrimonio = patrimonio; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
}