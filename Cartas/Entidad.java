package Cartas;


public abstract class Entidad {
    private String nom;
    private int nivell;
    private int puntsVida;

    public Entidad(String nom, int nivell, int puntsVida) {
        this.nom = nom;
        this.nivell = nivell;
        setPuntsVida(puntsVida);
    }

    public String getNom() { return nom; }
    public int getPuntsVida() { return puntsVida; }
    public int getNivell() { return nivell; }

    
    public void setNivell(int n) {
        if (n == this.nivell + 1) this.nivell = n;
    }

    
    public void setPuntsVida(int v) {
        this.puntsVida = (v < 0) ? 0 : v;
    }

    
    public void rebreDany(int quantitat) {
        System.out.println(this.nom + " rep " + quantitat + " punts de dany.");
        setPuntsVida(this.puntsVida - quantitat);
    }

    public abstract void atacar(); 
}