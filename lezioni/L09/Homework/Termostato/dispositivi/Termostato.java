/*
Termostato.java: copiate la cartella simulatore pkg di oggi in homework/termostato/. Nel package dispositivi
aggiungete Termostato, che implementa Accendibile e Regolabile: acceso o spento, temperatura int da 15 a 30
gradi (parte da 20), alza/abbassa di un grado solo se acceso; toString come termostato: acceso, 22 gradi (o
spento, 20 gradi). In app, ProvaTermostato: un Accendibile[] con un termostato e una lampada; alza il
termostato da spento (non cambia), accende tutti, alza due volte i regolabili con instanceof, stampa il termostato
e il suo livello, lo commuta e ristampa, conta gli accesi con quantiAccesi.
*/
package dispositivi;

public class Termostato implements Accendibile, Regolabile {
    private boolean attivo;
    private int temperatura;
    private static int MIN = 15;
    private static int MAX = 30;

    public Termostato(){
        temperatura = 20;
    }

    @Override 
    public void accendi(){
        attivo = true;
    }

    @Override 
    public void spegni(){
        attivo = false;
    }

    @Override 
    public boolean isAcceso(){
        return attivo;
    }

    @Override 
    public void alza(){
        if(attivo && temperatura < MAX){
            temperatura++;
        }
    }

    @Override
    public void abbassa(){
        if(attivo && temperatura > MIN){
            temperatura--;
        }
    }

    @Override 
    public int getLivello(){
        return temperatura;
    }

    @Override 
    public String toString(){
        return "termostato: " + temperatura + " gradi";
    }

}
