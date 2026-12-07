package forme;
public abstract class Forma implements Misurabile{
    private static int contatore;
    private String nome;

    public Forma(String nome){
        this.nome = nome;
        contatore++;
    }

    public static int getContatore(){
        return contatore;
    }

    public String getNome(){
        return nome;
    }

    @Override
    public String toString() {
        return "forma " + nome;
    }

}
