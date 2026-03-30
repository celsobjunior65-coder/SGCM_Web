package br.com.sgcm.service;

import modelo.Computador;
import dao.ComputadorDAO;

public class ComputadorService {
    
    private ComputadorDAO dao = new ComputadorDAO();

    // Este método substitui a lógica que ficava no "Botão Salvar"
    public void salvarComputador(Computador c) throws Exception {
        
        // Exemplo de SRP: A validação é responsabilidade do Service!
        if (c.getMarca() == null || c.getMarca().trim().isEmpty()) {
            throw new Exception("A marca do computador é obrigatória.");
        }
        
        if (c.getNumeroSerie() == null || c.getNumeroSerie().length() < 3) {
            throw new Exception("Número de série inválido.");
        }

        // Se passar pelas validações, aí sim chamamos o banco
        dao.inserir(c); 
        System.out.println("Log: Computador " + c.getModelo() + " validado e salvo com sucesso!");
    }
    
    // Novo método para a atividade: Cálculo de valor de manutenção
    // Regra: Se for urgente, taxa de 20% de acréscimo
    public double calcularOrcamentoManutencao(double valorPecas, boolean urgente) {
        double total = valorPecas + 100.0; // 100 é a mão de obra fixa
        if (urgente) {
            total = total * 1.20; // +20% de taxa de urgência
        }
        return total;
    }
    
    
}

