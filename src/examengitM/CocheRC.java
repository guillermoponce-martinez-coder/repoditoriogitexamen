package examengitM;

/**
 *
 * @author Jorge
 */
public class CocheRC {

    // atributos de la clase coche teledirigido
    int velocidad;
    String direccion;
    int bateria;

    // constructores
    CocheRC() {
        velocidad = 0;
        direccion = "Recto";
        bateria = 100;
    }

    CocheRC(int velocidad, String direccion, int bateria) {
        this.velocidad = velocidad;
        this.direccion = direccion;
        this.bateria = bateria;
    }
}