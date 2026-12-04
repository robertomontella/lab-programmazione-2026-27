package app;

import dispositivi.Accendibile;
import dispositivi.Regolabile;
import dispositivi.Lampada;
import dispositivi.Termostato;

/*
In app, ProvaTermostato: un Accendibile[] con un termostato e una lampada; alza il
termostato da spento (non cambia), accende tutti, alza due volte i regolabili con instanceof, stampa il termostato
e il suo livello, lo commuta e ristampa, conta gli accesi con quantiAccesi.
*/
public class ProvaTermostato {
   public static void main(String[] args) {
    Accendibile[] casa = {
        new Termostato(),
        new Lampada("cucina")
    };

    for(Accendibile a : casa){
        if(a instanceof Regolabile){
            Regolabile r = (Regolabile) a;
            r.alza();
        }
    }
    System.out.println(casa[0]);

    for(Accendibile a : casa){
        a.accendi();
    }

    for(Accendibile a : casa){
        if(a instanceof Regolabile){
            Regolabile r = (Regolabile) a;
            r.alza();
            r.alza();
        }
    }

    System.out.println(casa[0]);

    for(Accendibile a : casa){
        if(a instanceof Regolabile){
            Regolabile r = (Regolabile) a;
            r.abbassa();
            r.abbassa();
            r.abbassa();
            r.abbassa();
        }
    }

    System.out.println(casa[0]);

    System.out.println("accessi: " + Accendibile.quantiAccesi(casa));

   } 
}
