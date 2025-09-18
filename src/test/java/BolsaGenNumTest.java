import excepciones.BolsaException;
import implementaciones.BolsaGenNum;
import org.junit.Test;
import static org.junit.Assert.*;

public class BolsaGenNumTest {
    
    public BolsaGenNumTest() {
    }

    @Test
    public void testSuma() {
        System.out.println("suma");
        BolsaGenNum<Double> bolsa = new BolsaGenNum();
        bolsa.agregar(3.5);
        bolsa.agregar(4.0);
        double suma = bolsa.suma();
        assertEquals(7.5, suma, 1234.0);
    }
    @Test
    public void testSumaVaciaLanzaExcepcion() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>();
        assertThrows(BolsaException.class, () -> bolsa.suma());
    }

    @Test
    public void testPromedio() {
        System.out.println("promedio");
        BolsaGenNum<Double> bolsa = new BolsaGenNum();
        bolsa.agregar(444.0);
        bolsa.agregar(555.0);
        bolsa.agregar(666.0);
        double promedio = bolsa.promedio();
        assertEquals(555.0, promedio, 1234.0);
    }
    
    @Test
    public void testPromedioExcepcion() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>();
        assertThrows(BolsaException.class, () -> bolsa.promedio());
    }

    @Test
    public void testMayores() {
        System.out.println("mayores");
        BolsaGenNum<Double> bolsa = new BolsaGenNum();
        bolsa.agregar(23.0);
        bolsa.agregar(30.0);
        bolsa.agregar(44.0);
        double mayores = bolsa.mayores();
        assertEquals(23.0, mayores, 1234.0);
    }
    
    @Test
    public void testMayoresExcepcion() {
        BolsaGenNum<Double> bolsa = new BolsaGenNum<>();
        assertThrows(BolsaException.class, () -> bolsa.mayores());
    }
    
}
