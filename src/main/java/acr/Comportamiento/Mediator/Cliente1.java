package acr.Comportamiento.Mediator;

public class Cliente1 extends Cliente {

    public Cliente1(Mediator mediator) {
        super(mediator);
    }

    @Override
    void send(String mensaje) {
        mediator.send(mensaje, this);
    }

    @Override
    void mensajeRecivido(String mensaje) {
        System.out.println("Cliente1> "+mensaje);
    }
}
