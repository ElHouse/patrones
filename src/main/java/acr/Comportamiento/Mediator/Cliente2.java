package acr.Comportamiento.Mediator;

public class Cliente2 extends Cliente {

    public Cliente2(Mediator mediator) {
        super(mediator);
    }

    @Override
    void send(String mensaje) {
        mediator.send(mensaje, this);
    }

    @Override
    void mensajeRecivido(String mensaje) {
        System.out.println("Cliente2> " + mensaje);
    }
}
