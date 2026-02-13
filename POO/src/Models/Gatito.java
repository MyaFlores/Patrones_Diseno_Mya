package Models;

import processing.core.PApplet;

public class Gatito {

    private Posicion posicion;

    public Gatito(float x, float y) {
        this.posicion = new Posicion(x, y);
    }

    public void dibujar(PApplet p) {

        float x = posicion.getX();
        float y = posicion.getY();

        // 🟤 Cabeza
        p.fill(200, 150, 100);
        p.ellipse(x, y, 100, 100);

        // 🔺 Orejas
        p.triangle(x - 40, y - 40, x - 10, y - 80, x, y - 30);
        p.triangle(x + 40, y - 40, x + 10, y - 80, x, y - 30);

        // 👀 Ojos
        p.fill(255);
        p.ellipse(x - 20, y - 10, 20, 20);
        p.ellipse(x + 20, y - 10, 20, 20);

        p.fill(0);
        p.ellipse(x - 20, y - 10, 10, 10);
        p.ellipse(x + 20, y - 10, 10, 10);

        // 👃 Nariz
        p.fill(255, 100, 150);
        p.triangle(x - 5, y + 10, x + 5, y + 10, x, y + 20);

        // 😺 Boca
        p.line(x, y + 20, x - 10, y + 30);
        p.line(x, y + 20, x + 10, y + 30);

        // 🧵 Bigotes
        p.line(x - 30, y + 10, x - 60, y);
        p.line(x - 30, y + 15, x - 60, y + 15);
        p.line(x + 30, y + 10, x + 60, y);
        p.line(x + 30, y + 15, x + 60, y + 15);

        // 🟤 Cuerpo
        p.fill(200, 150, 100);
        p.ellipse(x, y + 100, 120, 140);

        // 🐾 Patitas
        p.ellipse(x - 30, y + 160, 30, 30);
        p.ellipse(x + 30, y + 160, 30, 30);
    }

    public void mover(float dx, float dy) {
        posicion.setX(posicion.getX() + dx);
        posicion.setY(posicion.getY() + dy);
    }

    public Posicion getPosicion() {
        return posicion;
    }
}

