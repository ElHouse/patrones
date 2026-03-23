package acr.Comportamiento.ChainOfResponsability.nivelTarjeta;

public abstract class CadenaAaprobacionTarjeta {

    private CadenaAaprobacionTarjeta next = null;

    abstract public CadenaAaprobacionTarjeta evaluacionSolicitud(int cantidad);
    abstract public void imprimir();

    protected void setNext(CadenaAaprobacionTarjeta next) {
        this.next = next;
    }

    protected CadenaAaprobacionTarjeta getNext() {
        return next;
    }
}
