package L07.Homework.Triangolo;

/*
una nuova forma per la gerarchia di oggi (copiate Forma, Cerchio e Rettangolo). Costruttore
Triangolo(String colore, double a, double b, double c), con i tre lati: se non formano un triangolo (uno
non positivo, o non minore della somma degli altri due) diventano 3, 4, 5; il controllo `e un metodo private static.
getA(), getB(), getC(), isEquilatero(), perimetro(), area() con la formula di Erone p(p− a)(p− b)(p− c)
(p semiperimetro), descrizione(). Il programma di prova mette in un Forma[] tre triangoli (uno non valido), un
cerchio e un rettangolo; stampa descrizione, area e perimetro di ciascuno e l’area totale (con l’areaTotale di oggi);
infine, con un cast, dice se il secondo triangolo `e equilatero.
*/


public class Triangolo extends Forma {
    private final double a;
    private final double b; 
    private final double c;

    private static boolean controllo(double a, double b, double c){
        return (a > 0 && b > 0 && c > 0) && (a < b+c && b < a+c && c < a+b);
    }

    public Triangolo(String colore, double a, double b, double c){
        super(colore);
        if(controllo(a, b, c)){
            this.a = a;
            this.b = b;
            this.c = c;
        } else {
            this.a = 3;
            this.b = 4;
            this.c = 5;
        }
    }

    public double getA(){
        return a;
    }

    public double getB(){
        return b;
    }

    public double getC(){
        return c;
    }

    public boolean isEquilatero(){
        return a == b && b == c;
    }

    @Override 
    public double perimetro(){
        return a + b + c;
    }

    @Override 
    public double area(){
    final double semiperimetro = perimetro()/2;
    return Math.sqrt(semiperimetro*((semiperimetro - a)*(semiperimetro - b)*(semiperimetro - c)));
    }

    @Override 
    public String descrizione(){
        return "Triangolo " + getColore();
    }
}
    
