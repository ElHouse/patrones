package acr.Comportamiento.Mediator;

public abstract class Cliente {

    protected Mediator mediator;

    public Cliente(Mediator mediator) {
        this.mediator = mediator;
    }

    abstract void send(String mensaje);

    abstract void mensajeRecivido(String mensaje);

}
