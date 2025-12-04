public class EstadoGrande implements EstadoJugador{
    private static EstadoGrande instanciaUnica;

    private EstadoGrande(){}

    public static EstadoGrande getInstance(){
        if(instanciaUnica == null){
            instanciaUnica = new EstadoGrande();
        }

        return instanciaUnica;

    }

    @Override
    public void saltar() throws Exception {
        System.out.println("Saltando muy alto!");
    }

    @Override
    public void disparar() throws Exception {
        throw new Exception("Ups! no puedo disparar aún.");
    }

    @Override
    public void recibirDanio(Jugador jugador) throws Exception {
       System.out.println("Eh recibido daño! Haciendome más pequeño...");
        jugador.setEstado(EstadoPequenio.getInstance());
    }

    @Override
    public void comerHonguito(Jugador jugador) throws Exception{
        System.out.println("Eh comido otro honguito! Activando modo fuego...");
        jugador.setEstado(EstadoFuego.getInstance());
    }
}
