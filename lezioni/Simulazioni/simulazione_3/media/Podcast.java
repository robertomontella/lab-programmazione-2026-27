package media;
public class Podcast extends Contenuto{
    private String autore;
    private int[] durataEpisodi;

    public Podcast(String titolo, String autore, int[] durataEpisodi){
        super(titolo);
        this.autore = autore;
        this.durataEpisodi = durataEpisodi.clone();
    }
    public String getAutore() {
        return autore;
    }
    
    public int numeroEpisodi(){
        return durataEpisodi.length;
    }

    @Override
    public int durataSecondi() {
        int durata=0;
        for (int i : durataEpisodi) {
            durata += i;
        }
        return durata;
    }


}
