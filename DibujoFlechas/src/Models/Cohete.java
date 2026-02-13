package Models;

import processing.core.PApplet;

public class Cohete {

    private Posicion posicion;

    public Cohete(float x, float y) {
        this.posicion = new Posicion(x, y);
    }

    public void dibujar(PApplet p) {

        float x = posicion.getX();
        float y = posicion.getY();

        // 🔹 Cuerpo (rectángulo)
        p.fill(180);
        p.rect(x, y, 40, 100);

        // 🔹 Punta (triángulo)
        p.fill(220, 0, 0);
        p.triangle(
            x, y,
            x + 40, y,
            x + 20, y - 40
        );

        // 🔹 Ventana (círculo)
        p.fill(0, 150, 255);
        p.ellipse(x + 20, y + 40, 25, 25);

        // 🔹 Aletas (triángulos laterales)
        p.fill(255, 0, 0);
        p.triangle(x, y + 80, x - 20, y + 100, x, y + 100);
        p.triangle(x + 40, y + 80, x + 60, y + 100, x + 40, y + 100);

        // 🔥 Fuego
        p.fill(255, 140, 0);
        p.triangle(
            x + 10, y + 100,
            x + 30, y + 100,
            x + 20, y + 140
        );
    }

    public void moverVertical(float velocidad) {
        posicion.setY(posicion.getY() - velocidad);
    }

    public void moverHorizontal(float velocidad) {
        posicion.setX(posicion.getX() + velocidad);
    }

    public Posicion getPosicion() {
        return posicion;
    }
}

