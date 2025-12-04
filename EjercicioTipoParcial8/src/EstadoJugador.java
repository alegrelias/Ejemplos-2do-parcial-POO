public interface EstadoJugador {
    public void saltar() throws Exception;
    public void disparar() throws Exception;
    public void recibirDanio(Jugador jugador) throws Exception;
    public void comerHonguito(Jugador jugador) throws Exception;
}
