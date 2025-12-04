public class Main {
    public static void main(String[] args) {
        Jugador mario = new Jugador();
        
        System.out.println("=== INICIO DEL JUEGO ===");

        try {
            System.out.println("\n1. Estado Inicial:");
            mario.saltar(); 
            
            try {
                mario.disparar(); 
            } catch (Exception e) {
                System.out.println("(Excepción esperada): " + e.getMessage());
            }

            System.out.println("\n2. Comiendo primer hongo:");
            mario.comerHonguito(); 
            mario.saltar();        

            System.out.println("\n3. Comiendo segundo hongo:");
            mario.comerHonguito(); 
            mario.disparar();      

            System.out.println("\n4. Recibiendo daño (Enemigo golpea):");
            mario.recibirDanio();  
            System.out.println("Estado actual: " + mario.getEstadoActual().getClass().getSimpleName());
            
            mario.recibirDanio();  
            System.out.println("Estado actual: " + mario.getEstadoActual().getClass().getSimpleName());

            System.out.println("\n5. Golpe final:");
            mario.recibirDanio();
            
            System.out.println("Intentando saltar después de morir...");
            mario.saltar(); 
        } catch (Exception e) {
            System.out.println("!!! GAME OVER !!! " + e.getMessage());
        }
    }
}
