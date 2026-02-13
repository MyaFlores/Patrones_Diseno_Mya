package repaso;

import processing.core.PApplet;
import models.*;

public class Repaso extends PApplet {

    Caja pasto;
    Caja casa;
    Caja puerta;

    Circulo sol;
    Circulo nube1;
    Circulo nube2;
    Circulo nube3;

    public static void main(String[] args) {
        PApplet.main(Repaso.class);
    }

    @Override
    public void settings() {
        size(Config.ANCHO, Config.ALTO);
    }

    @Override
public void setup() {

    // ===== PASTO =====
    pasto = new Caja();
    pasto.getPosicion().setX(0);
    pasto.getPosicion().setY(420);
    pasto.getDimension().setAncho(600);
    pasto.getDimension().setAlto(180);
    pasto.setColor(60, 180, 75); // verde

    // ===== CASA =====
    casa = new Caja();
    casa.getPosicion().setX(220);
    casa.getPosicion().setY(280);
    casa.getDimension().setAncho(160);
    casa.getDimension().setAlto(140);
    casa.setColor(210, 180, 140); // beige

    // ===== PUERTA =====
    puerta = new Caja();
    puerta.getPosicion().setX(285);
    puerta.getPosicion().setY(340);
    puerta.getDimension().setAncho(40);
    puerta.getDimension().setAlto(80);
    puerta.setColor(120, 70, 15); // café

    // ===== SOL =====
    sol = new Circulo();
    sol.getPosicion().setX(500);
    sol.getPosicion().setY(100);

    // ===== NUBES =====
    nube1 = new Circulo();
    nube1.getPosicion().setX(120);
    nube1.getPosicion().setY(120);

    nube2 = new Circulo();
    nube2.getPosicion().setX(160);
    nube2.getPosicion().setY(100);

    nube3 = new Circulo();
    nube3.getPosicion().setX(200);
    nube3.getPosicion().setY(120);
}


    @Override
    public void draw() {
        background(135, 206, 235); // cielo azul claro

        pasto.dibujar(this);
        casa.dibujar(this);
        puerta.dibujar(this);

        // Colores especiales para circulos
        fill(255, 204, 0); // sol
        sol.dibujar(this);

        fill(255); // nubes
        nube1.dibujar(this);
        nube2.dibujar(this);
        nube3.dibujar(this);
    }
}
