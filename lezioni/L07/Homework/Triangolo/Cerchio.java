package L07.Homework.Triangolo;

import java.lang.Math;
public class Cerchio extends Forma{
    private final double raggio;

    public Cerchio(String colore, double raggio){
        super(colore);
        if(raggio > 0){
            this.raggio = raggio;
        } else {
            this.raggio = 1;
        }
    }

    public double getRaggio(){
        return raggio;
    }
    
    @Override 
    public double area(){
        return raggio*Math.PI;
    }

    @Override 
    public double perimetro(){
        return 2*Math.PI*raggio;
    }

    @Override 
    public String descrizione(){
        return "cerchio " + getColore() + ", raggio " + raggio;
    }
}
