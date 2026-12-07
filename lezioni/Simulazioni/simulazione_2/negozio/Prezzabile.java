package negozio;


public interface Prezzabile {

    public double prezzoNetto();
    public double prezzoIvato();
    
    default double prezzoScontato(int percentuale){
        return prezzoIvato() * (1 - percentuale / 100.0);
    }

    static Prezzabile piuEconomico(Prezzabile[] v){
        if(v == null || v.length == 0){
            return null;
        }
        Prezzabile min = null;
        for(Prezzabile p : v){
            if(p != null && (min == null || p.prezzoIvato() < min.prezzoIvato())){
                min = p;
            }
        }
        return min;
    }

}