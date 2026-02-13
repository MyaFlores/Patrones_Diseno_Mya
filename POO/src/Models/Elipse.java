package Models;
import processing.core.PApplet;

public class Elipse extends Figura {
    
    public Elipse() {
        super();
    }
    
    @Override
    public void dibujar(PApplet p) {
        configurarPropiedades(p);
        
        float origenX = this.posicion.getX();
        float origenY = this.posicion.getY();
        int ancho = this.dimension.getHorizontal();
        int altura = this.dimension.getVertical();
        
        p.ellipse(origenX, origenY, ancho, altura);
    }
}