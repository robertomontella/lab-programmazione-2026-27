package L07.Homework.Triangolo;

/*
Il programma di prova mette in un Forma[] tre triangoli (uno non valido), un
cerchio e un rettangolo; stampa descrizione, area e perimetro di ciascuno e l’area totale (con l’areaTotale di oggi);
infine, con un cast, dice se il secondo triangolo `e equilatero.
*/

public class ProvaForme {

    public static double areaTotale(Forma[] F){
        double areaTotale=0;
        for(int i = 0; i < F.length; i++){
            areaTotale += F[i].area();
        }
        return areaTotale;
    }
    public static void main(String[] args){
        Forma[] F = new Forma[5];

        F[0] = new Triangolo("Rosso", -10, 4, 5);
        F[1] = new Triangolo("blu", 2, 3, 4);
        F[2] = new Triangolo("verde", 5, 5, 5);
        F[3] = new Cerchio("Rosa", 10);
        F[4] = new Rettangolo("Viola", 4, 4);

        for(int i = 0; i < F.length; i++){
            System.out.print(F[i].descrizione());
            System.out.print(" area: " + (F[i].area()));
            System.out.print(" perimetro: " + F[i].perimetro() + "\n");
        }

        System.out.println("Area Totale: " + areaTotale(F));
        
        System.out.println(((Triangolo)F[2]).isEquilatero()); 
        //Cast per trasformare F[2] in tipo triangolo per usare classe dichiarata solo in triangolo

    }
}
