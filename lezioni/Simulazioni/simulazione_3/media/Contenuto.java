package media;
public abstract class Contenuto implements Riproducibile{
    
    private static int contatore;
    private final String titolo;
    private int riproduzioni;

    public Contenuto(String titolo){
        this.titolo = titolo;
        riproduzioni = 0;
        contatore++;
    }

    public static int getContatore() {
        return contatore;
    }

    public int getRiproduzioni() {
        return riproduzioni;
    }

    public String getTitolo() {
        return titolo;
    }

    @Override
    public void riproduci() {
        riproduzioni++;
    }

    @Override
    public String formatoDurata() {
        return String.format("%02d:%02d", durataSecondi() / 60 ,durataSecondi() % 60);
    }  

    @Override
    public String toString() {
        return titolo + " (" + formatoDurata() + ")";
    }

    public abstract int durataSecondi();

    public static void bonusRiproduzioni(Contenuto[] v){
        if(v == null){
            return;
        }
        for (Contenuto contenuto : v) {
            if(contenuto instanceof Brano){
            Brano b = (Brano)contenuto;
            if(!"Anonimo".equals(b.getArtista())){
                b.riproduci();
            }
            
        } else if(contenuto instanceof Podcast){
               Podcast p = (Podcast)contenuto;
                for(int i=0; i<p.numeroEpisodi(); i++){
                    p.riproduci();
                    
                }
            }
        }
    }
}
