package Models;
import processing.core.PApplet;
import poo.InterfaceFiguras;

public class Figura implements InterfaceFiguras {
    
    protected Posicion posicion;
    protected Dimension dimension;
    protected Borde borde;
    protected int color;
    protected float velocidadX = 2;
    protected float velocidadY = 2;



    // Default Constructor
    public Figura() {
        this(new Posicion(), new Dimension(100, 100), new Borde(), 255);
    }

    // Full Constructor
    public Figura(Posicion posicion, Dimension dimension, Borde borde, int color) {
        this.posicion = posicion;
        this.dimension = dimension;
        this.borde = borde;
        this.color = color;
    }

    // Getters
    public Posicion getPosicion() { return this.posicion; }
    public Dimension getDimension() { return this.dimension; }
    public Borde getBorde() { return this.borde; }
    public int getColor() { return this.color; }

    // Setters
    public void setPosicion(Posicion nuevaPosicion) { this.posicion = nuevaPosicion; }
    public void setDimension(Dimension nuevaDimension) { this.dimension = nuevaDimension; }
    public void setBorde(Borde nuevoBorde) { this.borde = nuevoBorde; }
    
    public void setColor(int nuevoValor) {
        if (nuevoValor < 0) {
            System.out.println("Error: El número debe ser mayor o igual a 0...");
            return;
        }
        this.color = nuevoValor;
    }

    public void dibujar(PApplet p) {
        configurarPropiedades(p);
        float origenX = this.posicion.getX();
        float origenY = this.posicion.getY();
        int pixelesBase = this.dimension.getHorizontal();
        int pixelesAltura = this.dimension.getVertical();
        
        p.rect(origenX, origenY, pixelesBase, pixelesAltura);
    }

    public void configurarPropiedades(PApplet p) {
        p.stroke(this.borde.getColor());
        p.strokeWeight(this.borde.getAncho());
        p.fill(this.color);
    }

    @Override
    public void moverHorizontal(float direccion) {
    posicion.setX(posicion.getX() + velocidadX * direccion);

    }

    @Override
    public void moverVertical(float direccion) {
    posicion.setY(posicion.getY() + velocidadY * direccion);
   }
}