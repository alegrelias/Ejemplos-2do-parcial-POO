public class EstadoPequenio implements EstadoJugador{
    private static EstadoPequenio instanciaUnica;

    private EstadoPequenio(){}

    public static EstadoPequenio getInstance(){
        if(instanciaUnica == null){
            instanciaUnica = new EstadoPequenio();
        }

        return instanciaUnica;

    }
    
    @Override
    public void saltar() throws Exception {
        System.out.println("Salta un poco...");
    }

    @Override
    public void disparar() throws Exception{
        throw new Exception("Ups! no puedo disparar aún.");
    }

    @Override
    public void recibirDanio(Jugador jugador) throws Exception{
        System.out.println("Eh recibido demasiado daño! Preparandome para mi fin...");
        jugador.setEstado(EstadoMuerto.getInstance());
    }

    @Override
    public void comerHonguito(Jugador jugador) throws Exception{
        System.out.println("Eh comido un honguito! Creciendo de tamaño...");
        jugador.setEstado(EstadoGrande.getInstance());
    }
    
}
