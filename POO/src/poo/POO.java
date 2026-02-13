package poo;

import processing.core.PApplet;
import Models.*;

public class POO extends PApplet {

    Cohete cohete;

    int dirX = 0;
    int dirY = 0;

    @Override
    public void settings() {
        size(Config.ANCHO, Config.ALTO);
    }

    @Override
    public void setup() {
        cohete = new Cohete(250, 300);
    }

    @Override
    public void draw() {

        background(Config.COLOR_FONDO);

        // Cambiar color dinámicamente
        cohete.setColor(color(mouseX % 255, 100, 200));

        cohete.dibujar(this);
        cohete.mover(dirX, dirY);
    }

    @Override
    public void keyPressed() {

        if (keyCode == LEFT) dirX = -1;
        if (keyCode == RIGHT) dirX = 1;
        if (keyCode == UP) dirY = -1;
        if (keyCode == DOWN) dirY = 1;
    }

    @Override
    public void keyReleased() {
        dirX = 0;
        dirY = 0;
    }

    public static void main(String[] args) {
        PApplet.main("poo.POO");
    }
}
