package acr.Comportamiento.ChainOfResponsability.nivelTarjeta;

public class Oro extends CadenaAaprobacionTarjeta {

    public Oro(CadenaAaprobacionTarjeta next) {
        this.setNext(next);
    }

    @Override
    public CadenaAaprobacionTarjeta evaluacionSolicitud(int cantidad) {
        if (10_001 < cantidad && cantidad < 20_000) {
            return this;
        } else {
            return getNext().evaluacionSolicitud(cantidad);
        }
    }

    @Override
    public void imprimir() {
        System.out.println("Tarjeta sera ORO");

    }
}


