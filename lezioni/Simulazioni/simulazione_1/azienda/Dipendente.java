package azienda;

public abstract class Dipendente implements Retribuibile, Cloneable{

    private static int contatore;
    private final String tipo;
    private final String nome;
    
    public Dipendente(String tipo, String nome){
        this.tipo = tipo;
        this.nome = nome;
        contatore++;
    }

    public static int getContatore(){
        return contatore;
    }

    public String getTipo(){
        return tipo;
    }

    public String getNome(){
        return nome;
    }

    @Override
    public String toString() {
        return "dipendente " + tipo + ": " + nome;
    }
}