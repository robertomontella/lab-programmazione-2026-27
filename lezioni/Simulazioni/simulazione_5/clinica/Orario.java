package clinica;
import java.util.Objects;
public class Orario {
    private final int ore;
    private final int minuti;

    public Orario(int ore, int minuti){
        this.ore = ore;
        this.minuti = minuti;
    }

    public Orario(Orario altro){
        this.ore = altro.ore;
        this.minuti = altro.minuti;
    }

    public int getMinuti() {
        return minuti;
    }

    public int getOre() {
        return ore;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", ore,minuti);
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
        Orario o = (Orario)obj;
        return o.minuti == minuti && o.ore == ore;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ore,minuti);
    }
}
