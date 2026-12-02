package L08.Homework.Data;
/*
Data.java: una data del calendario, immutabile: giorno, mese e anno int (precondizione: data valida). Tre get;
isPrimaDi(Data altra); toString() nella forma 03/11/2026, giorno e mese sempre a due cifre (un metodo
private static aggiunge lo zero). ProvaData crea due date uguali e una diversa e stampa:== ed equals fra le due
uguali, il confronto dei loro hashCode, isPrimaDi nei due versi, una data concatenata a una stringa, e
Arrays.equals su due Data[] con date uguali ma oggetti distinti.
 */
import java.util.Objects;
public class Data {
private final int giorno;
private final int mese;    
private final int anno;    

public Data(int giorno, int mese, int anno){
    this.giorno = giorno;
    this.mese = mese;
    this.anno = anno;
}

public int getGiorno(){
    return giorno;
}
public int getMese(){
    return mese;
}
public int getAnno(){
    return anno;
}

public boolean isPrimaDi(Data altra){
    if(anno < altra.anno) return true;
    if(anno == altra.anno && mese < altra.mese) return true;
    if(anno == altra.anno && mese == altra.mese && giorno < altra.giorno) return true;
    else return false;
}

@Override 
public String toString(){
    return aggiungeZero(giorno) + "/" + aggiungeZero(mese) + "/" + anno;
}

private static String aggiungeZero(int valore){
    if(valore < 10){
        return "0" + valore;        
    }   else {
        return "" + valore;
    }
}

@Override
public boolean equals(Object obj){
    if(this == obj) {
        return true;
    }
    if(obj == null) {
        return false;
    }
    if(getClass() != obj.getClass()) {
        return false;
    }
    Data altra = (Data) obj;

    return giorno == altra.giorno && mese == altra.mese && anno == altra.anno;
}

@Override 
public int hashCode() {
    return Objects.hash(giorno,mese,anno);
}

}

