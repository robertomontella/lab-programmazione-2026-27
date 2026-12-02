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
public class Appuntamento implements Cloneable{
    final private String titolo;
    private Orario orario;

    public Appuntamento(String titolo, int ore, int min){
        this.titolo = titolo;
        this.orario = new Orario(ore, min);
    }

    public int getOre(){
        return orario.getOre();
    }

    public int getMinuti(){
        return orario.getMin();
    }

    public void posticipa(int n){
    orario.aggiungiMinuti(n);
    }

    @Override 
    public String toString(){
        return titolo + " alle " + orario;
    }

    @Override 
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
            return false;
        }
        Appuntamento altro = (Appuntamento) obj;
        return  titolo.equals(altro.titolo) && orario.equals(altro.orario);
    }

    @Override 
    public int hashCode(){
        return Objects.hash(titolo,orario);
    }

    @Override 
    public Appuntamento clone() 
            throws CloneNotSupportedException {
                Appuntamento copia = (Appuntamento) super.clone();

                copia.orario = orario.clone();

                return copia;
            }
}

