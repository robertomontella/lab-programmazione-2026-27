package L08.Homework.Data;
/*
ProvaData crea due date uguali e una diversa e stampa:== ed equals fra le due
uguali, il confronto dei loro hashCode, isPrimaDi nei due versi, una data concatenata a una stringa, e
Arrays.equals su due Data[] con date uguali ma oggetti distinti.
*/
import java.util.Arrays;
public class provaData {
    public static void main(String[] args) {
    Data d1 = new Data(20, 2, 2022);
    Data d2 = new Data(20, 2, 2022);
    Data d3 = new Data(12,3,1934);
    System.out.println(d1==d2);
    System.out.println(d1.equals(d2));
    
    System.out.println("Hashcode d1: " + d1.hashCode());
    System.out.println("Hashcode d2: " + d2.hashCode());

    System.out.println(d1.isPrimaDi(d3));
    System.out.println(d3.isPrimaDi(d1));

    System.out.println("Data 1: " + d1);

    Data[] Data1 = {d1, d2};
    Data[] Data2 = {new Data(20, 2, 2022), new Data(20, 2, 2022)};
    System.out.println(Arrays.equals(Data1, Data2));

    }
}
