package poo;

import processing.core.PApplet;

public interface InterfaceFiguras {

    void dibujar(PApplet p);

    void moverHorizontal(float direccion);

    void moverVertical(float direccion);

    public void setColor(int color);
}
