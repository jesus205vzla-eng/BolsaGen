import implementaciones.BolsaGen;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class BolsaGenTest {
    
    public BolsaGenTest() {
    }

    @Test
    public void testAgregar() {
        System.out.println("agregar");
        BolsaGen<String> bolsa = new BolsaGen<>();
        bolsa.agregar("Cuaderno");
        List<String> resultado = bolsa.mostrarElementos();
        assertEquals(1, resultado.size());
        assertEquals("Cuaderno", resultado.get(0));

    }

    @Test
    public void testRemover() {
        System.out.println("remover");
        BolsaGen<String> bolsa = new BolsaGen<>();
        bolsa.agregar("Cuaderno");
        String eliminado = bolsa.remover(0);
        assertEquals("Cuaderno", eliminado);
        
    }

    @Test
    public void testMostrarElementos() {
        System.out.println("mostrarElementos");
        BolsaGen<String> bolsa = new BolsaGen<>();
        bolsa.agregar("Cuaderno");
        assertThrows(IndexOutOfBoundsException.class, () -> {
        bolsa.remover(1);
    });

    }
    
}
