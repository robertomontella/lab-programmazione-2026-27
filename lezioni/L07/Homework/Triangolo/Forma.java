package L07.Homework.Triangolo;
/*
Un programma di disegno tiene in un array le forme
sul foglio: cerchi e rettangoli, ciascuno con un colore. Deve
stampare la descrizione di ogni forma, calcolare l’area totale e
trovare la forma pi`u grande.
*/
public abstract class Forma {

    private final String colore;

    public Forma(String colore){
     this.colore = colore;   
    }

    public String getColore(){
        return colore;
    }

    public abstract double area();
    public abstract double perimetro();

    public String descrizione(){
        return "forma " + colore;
    }

    public boolean piuGrandeDi(Forma altra){
        return area() > altra.area();
    }
}
