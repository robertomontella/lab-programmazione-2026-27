package L08.esercizi.esercitazione;

/*Complex.java


Un numero complesso è rappresentato nella forma a + bi, dove a è la parte reale e b la parte immaginaria.
Realizzare la classe Complex, immutabile, con:

due campi private final double: parte reale e parte immaginaria;
costruttore Complex(double re, double im);
metodi getRe() e getIm();
metodo somma(Complex z), che restituisce un nuovo numero complesso;
metodo prodotto(Complex z), che restituisce un nuovo numero complesso;
metodo modulo(), che restituisce √(re² + im²);
metodo toString(), nel formato:
3.0 + 4.0i;
1.0 - 2.0i se la parte immaginaria è negativa;
metodo equals(Object), usando i quattro controlli standard;
metodo hashCode(), coerente con equals.
Le operazioni devono creare nuovi oggetti senza modificare gli operandi.
Scrivere inoltre il programma ProvaComplex che:
crei i numeri complessi 3 + 4i, 3 + 4i e 1 - 2i;
stampi i risultati di somma e prodotto;
verifichi la differenza tra == ed equals;
verifichi la coerenza tra equals e hashCode;
provi il confronto con un oggetto di tipo diverso e con null;
verifichi Arrays.equals su due array di numeri complessi.

Risultati attesi:
3.0 + 4.0i
4.0 + 2.0i
11.0 - 2.0i
false
true
true
false
false
false
true
*/
import java.util.Objects;

public class Complex {

private final double re;
private final double im;

public Complex(double re, double im){
    this.re = re;
    this.im = im;
}

public double getRe(){
    return re;
}

public double getIm(){
    return im;
}

public Complex somma(Complex z){
    double newIm = im + z.im;
    double newRe = re + z.re;
    return new Complex(newRe, newIm);
}

public Complex prodotto(Complex z){
    double newRe = (re * z.re) - (im * z.im);
    double newIm = (re * z.im) + (im * z.re);
    return new Complex(newRe, newIm);
}

public double modulo(){
    return Math.sqrt(re * re + im * im);
}

@Override 
public String toString(){
    if(im < 0){
        return re + " - " + (-im) + "i";
    }else {
        return re + " + " + im + "i";
    }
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
        Complex altro = (Complex)obj;

        return Double.compare(re, altro.re) == 0 && Double.compare(im, altro.im) == 0; 
        //Double.compare restituisce 0 se sono uguali, neg se a<b, pos se a>b
    }

    @Override
    public int hashCode(){
        return Objects.hash(re, im);
    }
    
}

