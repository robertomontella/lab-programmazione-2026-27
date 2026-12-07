package forme;
public class Rettangolo extends Forma{
    private final double base;
    private final double altezza;

    public Rettangolo(double base, double altezza){
        super("rettangolo");
        this.base = base;
        this.altezza = altezza;
    }

    @Override
    public double area() {
        return base * altezza;
    }

    @Override
    public double perimetro() {
        return 2*(base + altezza); 
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
            return false;
        }
        Rettangolo r = (Rettangolo) obj;
        return Double.compare(r.altezza, altezza) == 0 && 
                Double.compare(r.base, base) == 0;
    }
}
