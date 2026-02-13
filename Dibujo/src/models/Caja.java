package models;

import processing.core.PApplet;

public class Caja {
    private Posicion posicion;
    private Dimension dimension;
    private int[] color;
    private Borde borde;
    
    public Caja(){
        this(new Posicion(), new Dimension(100,100), new Borde(), new int[]{255,255,255});
    }

    public Caja(Posicion posicion, Dimension dimension, Borde borde, int[] color){
        this.posicion = posicion;
        this.dimension = dimension;
        this.borde = borde;
        this.color = color;
    }

    public Posicion getPosicion(){
        return this.posicion;
    }
    
    public Dimension getDimension(){
        return this.dimension;
    }
    
    public Borde getBorde(){
        return this.borde;
    }
    
    public int[] getColor(){
        return this.color;
    }
    
    public void setPosicion(Posicion nuevaPosicion){
        this.posicion = nuevaPosicion;
    }
    
    public void setDimension(Dimension nuevaDimension){
        this.dimension = nuevaDimension;
    }
    
    public void setBorde(Borde nuevoBorde){
        this.borde = nuevoBorde;
    }
    
    public void setColor(int r, int g, int b){
        this.color = new int[]{r, g, b};
    }
    
    public void dibujar(PApplet p){
        p.stroke(0);
        p.strokeWeight(this.borde.getAncho());
        p.fill(color[0], color[1], color[2]);
        p.rect(
            posicion.getX(),
            posicion.getY(),
            dimension.getAncho(),
            dimension.getAlto()
        );
    }
}
