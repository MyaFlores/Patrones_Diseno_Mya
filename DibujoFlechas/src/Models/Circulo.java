package Models;
import processing.core.PApplet;

public class Circulo extends Figura {
    
    public Circulo() {
        super();
    }
    
    public Circulo(Posicion posicion, Dimension dimension, Borde borde, int color) {
        super(posicion, dimension, borde, color);
    }
    
    @Override
    public void dibujar(PApplet p) {
        configurarPropiedades(p);
        
        float x = this.posicion.getX();
        float y = this.posicion.getY();
        int ancho = this.dimension.getHorizontal();
        int alto = this.dimension.getVertical();
        
        p.ellipse(x, y, ancho, alto);
    }
}