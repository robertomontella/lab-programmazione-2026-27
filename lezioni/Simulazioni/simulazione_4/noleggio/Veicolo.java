package noleggio;

import java.util.Objects;

public abstract class Veicolo {
   private final Targa targa;
   private String marca;
   private double tariffaGiornaliera;  
   private static int contatore;

   public Veicolo(Targa targa, String marca, double tariffaGiornaliera){
    this.targa = new Targa(targa);
    this.marca = marca;
    this.tariffaGiornaliera = tariffaGiornaliera;
    contatore++;
   }

   public static int getContatore() {
       return contatore;
   }

   public String getMarca() {
       return marca;
   }

   public Targa getTarga() {
       return targa;
   }

   public double getTariffaGiornaliera() {
       return tariffaGiornaliera;
   }

   public abstract double calcolaCosto(int giorni);

   @Override
   public String toString() {
       return marca + " [" + targa + "]";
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
       Veicolo v = (Veicolo)obj;
       return v.targa.equals(targa);
   }

   @Override
   public int hashCode() {
       return Objects.hash(targa);
   }

   public static double totaleAutoConPosti(Veicolo[] flotta, int giorni, int minPosti){
    if(flotta == null){
        return 0;
    }
    double tot = 0;
    for(int i = 0; i<flotta.length ; i++){
        if(flotta[i] instanceof Auto){
            Auto a = (Auto)flotta[i];
            if(a.getPosti() >= minPosti){
                tot =+ a.calcolaCosto(giorni);
            }
        }
    }
    return tot;
   }

}

