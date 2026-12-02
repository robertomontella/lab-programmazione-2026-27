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

public class ContoRisparmio extends ContoBancario {
   public static final int saldoMinimo = 100;
   private double tassoAnnuo;
   
   public ContoRisparmio(String intestatario, double primo, double tasso){
    super(intestatario,primo);
    this.tassoAnnuo = tasso;
   }
   
   public double getTasso(){
    return tassoAnnuo;
   }

   //Preleva solo se l'importo da prelevare soddisfa le cond di contoBancario e non supera il saldo minimo
   @Override 
   public boolean preleva(double importo){
    if(getSaldo() - importo < saldoMinimo){
        return false;
    }
    return super.preleva(importo);
   }

   //Aggiunge gli interessi di un anno 
   public void aggiungiInteressi(){
    versa((getSaldo() * tassoAnnuo)/100);
   }

}
