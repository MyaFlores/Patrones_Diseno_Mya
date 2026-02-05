package models;

import processing.core.PApplet;

public class Circulo {

    private Posicion posicion;
    private Dimension dimension;
    private int color;
    private Borde borde;

    public Circulo() {
        this(new Posicion(), new Dimension(80, 80), new Borde(), 255);
    }

    public Circulo(Posicion posicion, Dimension dimension, Borde borde, int color) {
        this.posicion = posicion;
        this.dimension = dimension;
        this.borde = borde;
        this.color = color;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public void dibujar(PApplet p) {
        p.stroke(color);
        p.strokeWeight(borde.getAncho());
        p.fill(color);

        float x = posicion.getX();
        float y = posicion.getY();
        float ancho = dimension.getAncho();
        float alto = dimension.getAlto();

        p.ellipse(x, y, ancho, alto);
    }
}
