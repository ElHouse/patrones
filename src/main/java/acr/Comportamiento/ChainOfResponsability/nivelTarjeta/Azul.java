package acr.Comportamiento.ChainOfResponsability.nivelTarjeta;

public class Azul extends CadenaAaprobacionTarjeta {

    public Azul(CadenaAaprobacionTarjeta next) {
        this.setNext(next);
    }

    @Override
    public CadenaAaprobacionTarjeta evaluacionSolicitud(int cantidad) {
        if (0 < cantidad && cantidad < 10_000) {
            return this;
        } else {
            return getNext().evaluacionSolicitud(cantidad);
        }
    }
    @Override
    public void imprimir() {
        System.out.println("Tarjeta sera AZUL");
    }
}
