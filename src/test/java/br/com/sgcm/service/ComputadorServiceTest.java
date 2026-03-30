package br.com.sgcm.service;



import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ComputadorServiceTest {

    @Test
    public void deveCalcularOrcamentoComUrgencia() {
        ComputadorService service = new ComputadorService();
        // Cálculo: (200 peças + 100 mão de obra) * 1.20 urgência = 360
        double resultado = service.calcularOrcamentoManutencao(200.0, true);
        
        // O terceiro número (0.001) é apenas para margem de erro de decimal
        assertEquals(360.0, resultado, 0.001);
    }

    @Test
    public void deveCalcularOrcamentoSemUrgencia() {
        ComputadorService service = new ComputadorService();
        // Cálculo: 200 peças + 100 mão de obra = 300
        double resultado = service.calcularOrcamentoManutencao(200.0, false);
        
        assertEquals(300.0, resultado, 0.001);
    }
}