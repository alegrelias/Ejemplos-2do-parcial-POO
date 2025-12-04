public class EstadoMuerto implements EstadoJugador{
    private static EstadoMuerto instanciaUnica;

    private EstadoMuerto(){}

    public static EstadoMuerto getInstance(){
        if(instanciaUnica == null){
            instanciaUnica = new EstadoMuerto();
        }

        return instanciaUnica;

    }

    @Override
    public void saltar() throws Exception {
        throw new Exception("Ups! No puedo hacer eso, estoy muerto.");
    }

    @Override
    public void disparar() throws Exception {
        throw new Exception("Ups! No puedo hacer eso, estoy muerto.");
    }

    @Override
    public void recibirDanio(Jugador jugador) throws Exception {
       throw new Exception("Ups! No puedo hacer eso, estoy muerto.");
    }

    @Override
    public void comerHonguito(Jugador jugador) throws Exception{
        throw new Exception("Ups! No puedo hacer eso, estoy muerto.");
    }
    
}
