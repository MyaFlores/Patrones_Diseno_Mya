package Models;

import processing.core.PApplet;

public class Robot extends Figura {

    private Dimension cabeza;
    private Dimension ojo;
    private Dimension pierna;

    private float velocidad = 5;

    public Robot(Posicion posicion, Dimension cuerpo,
                 Borde borde, int color,
                 Dimension cabeza,
                 Dimension ojo,
                 Dimension pierna) {

        super(posicion, cuerpo, borde, color);

        this.cabeza = cabeza;
        this.ojo = ojo;
        this.pierna = pierna;
    }

    @Override
    public void dibujar(PApplet p) {

        configurarPropiedades(p);

        float x = posicion.getX();
        float y = posicion.getY();

        // CUERPO
        p.rect(x, y, dimension.getHorizontal(), dimension.getVertical());

        // CABEZA
        p.rect(x + 20, y - cabeza.getVertical(),
               cabeza.getHorizontal(), cabeza.getVertical());

        // OJOS
        p.fill(0);
        p.ellipse(x + 35, y - cabeza.getVertical() + 20,
                  ojo.getHorizontal(), ojo.getVertical());

        p.ellipse(x + 65, y - cabeza.getVertical() + 20,
                  ojo.getHorizontal(), ojo.getVertical());

        // PIERNAS
        p.fill(color);
        p.rect(x + 15, y + dimension.getVertical(),
               pierna.getHorizontal(), pierna.getVertical());

        p.rect(x + 65, y + dimension.getVertical(),
               pierna.getHorizontal(), pierna.getVertical());
    }

    public void mover(int dirX, int dirY, int limiteAncho, int limiteAlto) {

        float nuevaX = posicion.getX() + dirX * velocidad;
        float nuevaY = posicion.getY() + dirY * velocidad;

        float anchoTotal = dimension.getHorizontal();
        float altoTotal = dimension.getVertical() + pierna.getVertical();

        // Limites horizontales
        if (nuevaX >= 0 && nuevaX + anchoTotal <= limiteAncho) {
            posicion.setX(nuevaX);
        }

        // Limites verticales
        if (nuevaY - cabeza.getVertical() >= 0 &&
            nuevaY + altoTotal <= limiteAlto) {
            posicion.setY(nuevaY);
        }
    }
}
