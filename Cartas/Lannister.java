package Cartas;

public class Lannister extends Entidad {
    public Lannister(String nom, int nivell, int puntsVida) { super(nom, nivell, puntsVida + 100); }
    @Override public void atacar() { System.out.println(getNom() + " ataca salvajemente."); }
}