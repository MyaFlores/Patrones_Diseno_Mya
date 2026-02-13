package models;

public class Dimension {

    private int ancho;
    private int alto;

    public Dimension(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    //Parametos
    public Dimension() {
        this(0, 0);
    }

    public int getAncho() {
        return ancho;
    }

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public int getAlto() {
        return alto;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }
}


