package L08.Homework.Appuntamento;
/*
Appuntamento.java (con Orario.java): Orario modificabile, ore e minuti, con aggiungiMinuti(int n) (n ≥0;
passata la mezzanotte si riparte da 00:00), toString nella forma 09:30 e clone() superficiale. Appuntamento ha
un titolo e un Orario che crea nel costruttore Appuntamento(String titolo, int ore, int minuti)
(composizione); getOre() e getMinuti() delegano all’orario; posticipa(int n); toString come Ricevimento
alle 09:30; clone() con copia profonda. ProvaAppuntamento clona un appuntamento, posticipa solo la copia e
stampa entrambi ed equals, prima e dopo.
*/
import java.util.Objects;
public class Orario implements Cloneable{
    private int ore;
    private int min;

    public Orario(int ore, int min){
        if(ore < 24 && min < 60){
            this.ore = ore;
            this.min = min;
        } else {
            this.ore = 0;
            this.min = 0;
        }
    }

    public void aggiungiMinuti(int n){
        int minTot = min+n;
        int oreExtra = minTot/60;
        min = minTot % 60;
        ore = (ore + oreExtra) % 24;
    }   

    public int getOre(){
        return ore;
    }

    public int getMin(){
        return min;
    }

    @Override 
    public String toString(){
        return String.format("%02d:%02d", ore,min);
    }

    @Override
    public Orario clone()
            throws CloneNotSupportedException {
        return (Orario) super.clone();
    }

    @Override
    public boolean equals(Object obj){
        if(obj == this) {return true;}
        if(getClass() != obj.getClass()) {return false;}
        if(obj == null) {return false;}
        Orario altro = (Orario) obj;
        return ore == altro.ore && min == altro.min;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(ore,min);
    }

}

