package L08.Homework.Appuntamento;
/*
Appuntamento.java (con Orario.java): Orario modificabile, ore e minuti, con aggiungiMinuti(int n) (n ≥0;
passata la mezzanotte si riparte da 00:00), toString nella forma 09:30 e clone() superficiale. Appuntamento ha
un titolo e un Orario che crea nel costruttore Appuntamento(String titolo, int ore, int minuti)
(composizione); getOre() e getMinuti() delegano all’orario; posticipa(int n); toString come Ricevimento
alle 09:30; clone() con copia profonda. ProvaAppuntamento clona un appuntamento, posticipa solo la copia e
stampa entrambi ed equals, prima e dopo.
*/
public class provaAppuntamento {
    public static void main(String[] args) 
            throws CloneNotSupportedException {
        Appuntamento originale = new Appuntamento("Ricevimento" , 9, 30);
        Appuntamento copia = originale.clone();

        System.out.println(originale);
        System.out.println(copia);

        System.out.println(originale == copia);
        System.out.println(originale.equals(copia));

        copia.posticipa(100);
        
        System.out.println(originale);
        System.out.println(copia);

        System.out.println(originale.equals(copia));
    }
}
