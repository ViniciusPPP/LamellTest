

import Service.CalculadoraService;
import org.junit.Test;
import static org.junit.Assert.*;

public class VendaServiceTest {
    @Test
    public void deveCalcularTotalVendaCorretamente() {
        CalculadoraService service = new CalculadoraService();
        double resultado = service.calcularTotalVenda(12.0, 12);
        assertEquals(144.0, resultado, 0.001);
    }
}