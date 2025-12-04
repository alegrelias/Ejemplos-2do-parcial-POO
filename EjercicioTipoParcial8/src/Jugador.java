public class Jugador {
    private EstadoJugador estadoActual;

    public Jugador(){
        this.estadoActual = EstadoPequenio.getInstance();
    }

    public void saltar() throws Exception {
        estadoActual.saltar();
    }

    public void disparar() throws Exception {
        estadoActual.disparar();
    }

    public void recibirDanio() throws Exception {
        estadoActual.recibirDanio(this);
    }
    
    public void comerHonguito() throws Exception {
        estadoActual.comerHonguito(this);
    }

    public void setEstado(EstadoJugador nuevoEstado){
        this.estadoActual = nuevoEstado;
        System.out.println("--> Transición: Cambio de estado a: " + nuevoEstado);
    }

    public EstadoJugador getEstadoActual() {
        return estadoActual;
    }
}
