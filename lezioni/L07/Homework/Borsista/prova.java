package L07.Homework.Borsista;
/*
Borsista.java: estende lo Studente di oggi (copiate Persona e Studente). Importo annuo della borsa, double
positivo; costruttore con quattro parametri; getImportoBorsa(); rataMensile(), l’importo diviso 12;
descrizione() ridefinita. Il programma di prova crea un borsista e chiama su di lui un metodo di Persona, uno di
Studente e uno di Borsista; mette in un Persona[] una persona, uno studente e il borsista e stampa le descrizioni
con stampa(Persona x); infine assegna il borsista a un riferimento Studente e ne stampa la descrizione.
*/

public class prova {

    public static void Stampa(Persona x){
    System.out.println(x.descrizione());
}
    public static void main(String[] args) {
        Borsista b1 = new Borsista("aaa", "b", "asmfdskf", 1000);
        System.out.println("Nome b1: " + b1.getNome());
        System.out.println("Matricola b1: " + b1.getMatricola());
        System.out.println("Importo Borsa b1: " + b1.getImportoBorsa());

        Persona[] p = new Persona[3];
        p[0] = new Persona("a", "b");
        p[1] = new Studente("f", "g", "dfdsf");
        p[2] = new Borsista("h", "ds", "fbdf", 1000);
        
        Stampa(p[0]);
        Stampa(p[1]);
        Stampa(p[2]);


    }
}
