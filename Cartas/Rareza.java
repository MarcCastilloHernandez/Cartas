package Cartas;

public enum Rareza {
    COMUN(1), 
    VALIRYO(5), 
    AEGON_EL_CONQUISTADOR(25); 

    private final int bonus;

    Rareza(int bonus) {
        this.bonus = bonus;
    }

    public int getBonus() { return bonus; }
}