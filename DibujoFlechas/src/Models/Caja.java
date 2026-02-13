package Models;

public class Caja extends Figura {
    
    // Default constructor
    public Caja() {
        // Calls the default constructor of Figura
        super();
    }
    
    // Full constructor
    public Caja(Posicion posicion, Dimension dimension, Borde borde, int color) {
        // Passes the data up to the Figura constructor
        super(posicion, dimension, borde, color);
    }
}