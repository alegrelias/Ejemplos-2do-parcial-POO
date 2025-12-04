public class EstadoFuego implements EstadoJugador{
    private static EstadoFuego instanciaUnica;

    private EstadoFuego(){}

    public static EstadoFuego getInstance(){
        if(instanciaUnica == null){
            instanciaUnica = new EstadoFuego();
        }

        return instanciaUnica;

    }

    @Override
    public void saltar() throws Exception {
        System.out.println("Saltando muy alto!");
    }

    @Override
    public void disparar() throws Exception {
        System.out.println("Disparando fuego!");
    }

    @Override
    public void recibirDanio(Jugador jugador) throws Exception {
       System.out.println("Eh recibido daño! Perdiendo poder...");
        jugador.setEstado(EstadoGrande.getInstance());
    }

    @Override
    public void comerHonguito(Jugador jugador) throws Exception{
        throw new Exception("Ya eh comido demasiados hongos, no puedo comer más.");
    }
}
