package Models;

import poo.Config;
import poo.InterfaceFiguras;
import processing.core.PApplet;

public class Cohete implements InterfaceFiguras {

    private Posicion posicion;
    private float velocidad;

    // Colores encapsulados
    private int colorCuerpo;
    private int colorPunta;
    private int colorVentana;
    private int colorAletas;
    private int colorFuego;

    // Dimensiones encapsuladas
    private final int ancho = 40;
    private final int alto = 100;

    public Cohete(float x, float y) {

        this.posicion = new Posicion(x, y);
        this.velocidad = 5;

        // Colores por defecto
        this.colorCuerpo = 255;
        this.colorPunta = 0xffAE00FF;
        this.colorVentana = 0xff0096FF;
        this.colorAletas = 0xff0022FF;
        this.colorFuego = 0xffFF8C00;
    }

    @Override
    public void dibujar(PApplet p) {

        float x = posicion.getX();
        float y = posicion.getY();

        // CUERPO
        p.fill(colorCuerpo);
        p.rect(x, y, ancho, alto);

        // PUNTA
        p.fill(colorPunta);
        p.triangle(
                x, y,
                x + ancho, y,
                x + ancho / 2, y - 40
        );

        // VENTANA
        p.fill(colorVentana);
        p.ellipse(x + ancho / 2, y + 40, 25, 25);

        // ALETAS
        p.fill(colorAletas);
        p.triangle(x, y + 80, x - 20, y + 100, x, y + 100);
        p.triangle(x + ancho, y + 80, x + 60, y + 100, x + ancho, y + 100);

        // FUEGO
        p.fill(colorFuego);
        p.triangle(
                x + 10, y + alto,
                x + 30, y + alto,
                x + 20, y + alto + 40
        );
    }

    // Movimiento con límites reales
    public void mover(float dirX, float dirY) {

        float nuevaX = posicion.getX() + dirX * velocidad;
        float nuevaY = posicion.getY() + dirY * velocidad;

        // Límites horizontales
        nuevaX = PApplet.constrain(nuevaX, 0, Config.ANCHO - ancho);

        // Límites verticales (considerando punta y fuego)
        nuevaY = PApplet.constrain(nuevaY, 40, Config.ALTO - alto - 40);

        posicion.setX(nuevaX);
        posicion.setY(nuevaY);
    }

    @Override
    public void setColor(int nuevoColor) {
        this.colorCuerpo = nuevoColor;
    }

    public void setVelocidad(float velocidad) {
        if (velocidad > 0) {
            this.velocidad = velocidad;
        }
    }

    public Posicion getPosicion() {
        return posicion;
    }

    @Override
    public void moverHorizontal(float direccion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void moverVertical(float direccion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
