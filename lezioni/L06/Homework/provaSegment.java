package L06.Homework;

/*
Segment.java: un segmento del piano, dato dai suoi estremi: due Point2D.
Il programma di prova riceve le coordinate degli estremi dalla riga di comando:
java L06.Homework.ProvaSegment 0 0 3 4
*/
public class ProvaSegment {

    public static void main(String[] args) {
        double x1 = Double.parseDouble(args[0]);
        double y1 = Double.parseDouble(args[1]);
        double x2 = Double.parseDouble(args[2]);
        double y2 = Double.parseDouble(args[3]);

        Point2D a = new Point2D(x1, y1);
        Point2D b = new Point2D(x2, y2);

        Segment ab = new Segment(a, b);
        Segment ba = new Segment(b, a);

        System.out.println("Lunghezza: " + ab.length());

        Point2D mid = ab.midPoint();
        System.out.println("Punto medio: (" + mid.getX()
                + ", " + mid.getY() + ")");

        System.out.println("Confronto con equals (AB e BA sono uguali?): "
                + ab.equals(ba));
        System.out.println("Confronto con == (puntano allo stesso oggetto?): "
                + (ab == ba));
    }
}
