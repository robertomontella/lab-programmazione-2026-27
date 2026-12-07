package noleggio;
import java.util.Objects;
public class Targa {
    private final String codice;
    private final int anno;

    public Targa(String codice, int anno){
        this.codice = codice;
        this.anno = anno;
    }

    public Targa(Targa altra){
        this(altra.codice, altra.anno);
    }

    public String getCodice(){
        return codice;
    }

    public int getAnno(){
        return anno;
    }

    @Override
    public String toString(){
        return codice + " (" + anno + ")";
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
        Targa t = (Targa) obj;
        return t.codice.equals(codice);
        
    }

    @Override
    public int hashCode(){
        return Objects.hash(codice);
    }
}
