package L07.Homework.Triangolo;

public class Rettangolo extends Forma {
    private final double base;
    private final double altezza;

    public Rettangolo(String colore, double base, double altezza){
        super(colore);
        if(base > 0){
            this.base = base;
        } else {
            this.base = 1;
        }
        if(altezza > 0){
            this.altezza = altezza;
        } else {
            this.altezza = 1;
        }
    }

    @Override 
    public double area(){
        return base*altezza;
    }

    @Override 
    public double perimetro(){
        return (base+altezza)*2;
    }

    public double getAltezza(){
        return altezza;
    }

    public double getBase(){
        return base;
    }

    public boolean isQuadratro(){
        return base == altezza;
    }

    @Override 
    public String descrizione(){
        if(isQuadratro()){
        return "quadratro " + getColore() + " " + base  + " x " + altezza;
        }
        else {
        return "rettangolo " + getColore() + " " + base + " x " + altezza;
        }
            
    }
}

