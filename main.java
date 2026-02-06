import java.util.ArrayList;
import Cartas.*; 

public class main {
    public static void main(String[] args) {
      
        ArrayList<Entidad> personajes = new ArrayList<>();

        
        Stark jon = new Stark("Jon Snow", 1, 100, 10);
        Lannister jaime = new Lannister("Jaime", 1, 100);
        Targaryen dany = new Targaryen("Daenerys", 1, 80, 50);

        personajes.add(jon);
        personajes.add(jaime);
        personajes.add(dany);

        System.out.println("--- PROVA DE BATALLA (BITQUEST) ---");

        
        for (Entidad e : personajes) {
           
            e.atacar();
            
            
            if (e instanceof CartaEspecial) {
                
                ((CartaEspecial) e).usarCartaEspecial(jon, Rareza.AEGON_EL_CONQUISTADOR);
                
               
                ((CartaEspecial) e).usarCartaEspecial(jon, Rareza.COMUN);
            }
        }

        
        System.out.println("\n--- ACCÉS DENEGAT (Hack Check) ---");
        
        
        jon.setNivell(99);   
        jon.setPuntsVida(-500); 

        System.out.println("Nivel: " + jon.getNivell() + " | Vida: " + jon.getPuntsVida());
        
        if (jon.getPuntsVida() == 0) {
            System.out.println("Resultado: ACCÉS DENEGAT - El sistema es robusto.");
        }
    }
}