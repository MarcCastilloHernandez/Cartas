package Cartas;

public class Targaryen extends Entidad implements CartaEspecial {
    private int mana;

    public Targaryen(String nom, int nivell, int puntsVida, int mana) {
        super(nom, nivell, puntsVida);
        this.mana = mana;
    }

    @Override
    public void atacar() {
        System.out.println(getNom() + " Drogo, DRAKARIS!!! (Mana: " + mana + ")");
    }

    @Override
    public void usarCartaEspecial(Entidad objetivo, Rareza rareza) {
        int danyBase = 5;
        int danyFinal = danyBase + rareza.getBonus();
        
        System.out.println("¡CARTA RAREZA " + rareza + "!: Atac de el gran Vhagar contra " + objetivo.getNom());
        objetivo.rebreDany(danyFinal);
    }
}