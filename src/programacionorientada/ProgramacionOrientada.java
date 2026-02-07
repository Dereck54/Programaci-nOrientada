package programacionorientada;

import Clases.Persona;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author Luis Villatoro
 */
public class ProgramacionOrientada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        BigDecimal altura = new BigDecimal(1.72);
        BigDecimal peso = new BigDecimal(174);
        Persona persona = new Persona(altura,"Juanito Tun Tun","M",peso,"45-584","74548");
        System.out.println("El nombre es "+persona.getNombre());
        System.out.println("El DPI es "+persona.getDpi());
        System.out.println("El Telefono es "+persona.getTelefono());
        System.out.println("El altura es "+persona.getAltura().setScale(2, RoundingMode.HALF_UP));
        System.out.println("El peso es "+persona.getPeso());
        System.out.println("El genero es "+persona.getGenero());
        
//        ++++++++++++++++++++++++++++ENVIO DE DOS VALORES A LA CLASE PERSONA++++++++++++++++++++++++++++++++
        Persona persona2 = new Persona();
        persona2.setDpi("7565-865-6956");
        persona2.setNombre("Daniel Rodriguez");
        System.out.println("El DPI es "+persona2.getDpi());
        System.out.println("El nombre es "+persona2.getNombre());
    }
    
}
