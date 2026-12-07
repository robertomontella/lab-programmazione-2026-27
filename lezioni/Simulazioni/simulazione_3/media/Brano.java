package media;

public class Brano extends Contenuto{
    private String artista;
    private int durataSec;

    public Brano(String titolo, String artista, int durataSec){
        super(titolo);
        this.artista = artista;
        this.durataSec = durataSec;
    }

    public String getArtista() {
        return artista;
    }

    @Override
    public int durataSecondi() {
        return durataSec;
    }
}