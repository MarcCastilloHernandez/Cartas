package Cartas;

public class Stark extends Entidad {
    private int resistencia; 
    public Stark(String nom, int nivell, int puntsVida, int resistencia) {
        super(nom, nivell, puntsVida);
        this.resistencia = resistencia;
    }
    @Override
    public void rebreDany(int quantitat) {
        int danyReal = Math.max(0, quantitat - resistencia); 
        super.rebreDany(danyReal);
    }
    @Override public void atacar() { System.out.println(getNom() + " ataca con fuerza física."); }
}