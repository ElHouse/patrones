package acr.Comportamiento.Mediator;

public class MediatorImpl implements Mediator {

    private Cliente cliente1;
    private Cliente cliente2;

    public void setCliente1(Cliente c) {
        this.cliente1 = c;
    }

    public void setCliente2(Cliente c) {
        this.cliente2 = c;
    }

    @Override
    public void send(String message, Cliente cliente) {
        if (cliente == cliente1) {
            cliente2.mensajeRecivido(message);
        } else if (cliente == cliente2) {
            cliente1.mensajeRecivido(message);
        }
    }
}
