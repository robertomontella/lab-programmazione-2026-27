package L07.Homework.ContoRisparmio;
/*
ContoRisparmio.java: estende il ContoBancario della lezione 6 (copiatelo). Ha un tasso annuo in percentuale e la
costante di classe SALDO MINIMO, 100. Costruttore ContoRisparmio(String intestatario, double primo,
double tasso); getTasso(); preleva ridefinito: false anche se il prelievo porterebbe il saldo sotto SALDO MINIMO,
altrimenti come in ContoBancario; aggiungiInteressi() versa gli interessi di un anno (saldo per tasso diviso 100).
Il programma di prova mette in un ContoBancario[] un conto normale e uno di risparmio, entrambi con 500; chiede
a ciascuno un prelievo di 450 e poi uno di 300, stampando risultati e saldi; aggiunge gli interessi al conto di
risparmio; prova un trasferimento per verso.
*/

public class Conto {
    public static void main(String[] args) {
        ContoBancario conto1 = new ContoBancario("Fabi", 500);
        ContoRisparmio conto2 = new ContoRisparmio("a", 500, 3);

        System.out.println("Conto 1: " + conto1.getSaldo());
        System.out.println("Conto 2: " + conto2.getSaldo());
        conto1.preleva(450);
        System.out.println("conto1 saldo1: " + conto1.getSaldo());
        conto1.preleva(300);
        System.out.println("conto1 saldo2: " + conto1.getSaldo());
        conto2.preleva(450);
        System.out.println("conto2 saldo1: " + conto2.getSaldo());
        conto2.preleva(300);
        System.out.println("conto2 saldo2: " + conto2.getSaldo());

        conto2.aggiungiInteressi();
        System.out.println("conto2 dopo interessi: " + conto2.getSaldo());

        conto1.trasferisci(conto2, 100);
        System.out.println("conto1 trasferimeto1: " + conto1.getSaldo());
        System.out.println("conto2 trasferimeto1: " + conto2.getSaldo());


        conto2.trasferisci(conto1, 50);
        System.out.println("conto1 trasferimeto2: " + conto1.getSaldo());
        System.out.println("conto2 trasferimeto2: " + conto2.getSaldo());


    }
}
