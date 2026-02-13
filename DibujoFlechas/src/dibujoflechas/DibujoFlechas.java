package dibujoflechas;

import processing.core.PApplet;
import Models.*;


public class DibujoFlechas extends PApplet{

    Caja caja1;
    Caja caja2;
    Elipse elipse;
    Cohete cohete;

    @Override
    public void settings() {
        size(Config.ANCHO, Config.ALTO);
    }

    @Override
    public void setup() {
        // Initialize objects
        caja1 = new Caja();
        caja2 = new Caja(); 
        elipse = new Elipse();
        cohete = new Cohete(280, 400);

        
        // Setup positions
       elipse.getPosicion().setX(300);
       elipse.getPosicion().setY(300);

        caja1.getPosicion().setX(random(0, 500));
        caja1.getPosicion().setY(random(0, 500));
        
        caja2.getPosicion().setX(random(0, 500));
        caja2.getPosicion().setY(random(0, 500));
    }

    @Override
    public void draw() {         
        //caja1.dibujar(this);
        //caja1.moverHorizontal();
        //elipse.dibujar(this);
        background(Config.COLOR_FONDO);
        cohete.dibujar(this);

    }
    
    @Override
public void keyPressed() {
    
    float velocidad = 5;

if (keyCode == UP) {
    cohete.moverVertical(velocidad);
}

if (keyCode == DOWN) {
    cohete.moverVertical(-velocidad);
}

if (keyCode == LEFT) {
    cohete.moverHorizontal(-velocidad);
}

if (keyCode == RIGHT) {
    cohete.moverHorizontal(velocidad);
}

}

    
    public static void main(String[] args) {
        PApplet.main("dibujoflechas.DibujoFlechas");
    }
}