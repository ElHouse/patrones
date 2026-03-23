package acr.Comportamiento.ChainOfResponsability.nivelTarjeta;

public class Platino extends CadenaAaprobacionTarjeta {

    @Override
    public CadenaAaprobacionTarjeta evaluacionSolicitud(int cantidad) {
        if (20_001 < cantidad) {
            return this;
        } else {
            throw new RuntimeException("No puede ser manejada");
        }
    }

    @Override
    public void imprimir() {
        System.out.println("Tarjeta sera PLATINO");
    }
}
