package acr.Comportamiento.ChainOfResponsability;

import acr.Comportamiento.ChainOfResponsability.nivelTarjeta.Azul;
import acr.Comportamiento.ChainOfResponsability.nivelTarjeta.CadenaAaprobacionTarjeta;
import acr.Comportamiento.ChainOfResponsability.nivelTarjeta.Oro;
import acr.Comportamiento.ChainOfResponsability.nivelTarjeta.Platino;

public class TestCadena {

    private CadenaAaprobacionTarjeta tarjeta;

    public TestCadena() {
        Platino platino = new Platino();
        Oro oro = new Oro(platino);
        tarjeta = new Azul(oro);
    }

    /*
        0 - 10,000 azul
        10,001 a 20,000 oro
        20,001  platino

    */
    public CadenaAaprobacionTarjeta obtenerTarjetaPorCantidad(int cantidad) {
        return tarjeta.evaluacionSolicitud(cantidad);
    }

    public static void main(String[] args) {
        TestCadena cadena = new TestCadena();
        CadenaAaprobacionTarjeta azul = cadena.obtenerTarjetaPorCantidad(1);
        CadenaAaprobacionTarjeta oro = cadena.obtenerTarjetaPorCantidad(10_500);
        CadenaAaprobacionTarjeta platino = cadena.obtenerTarjetaPorCantidad(30_000);

        azul.imprimir();
        oro.imprimir();
        platino.imprimir();
    }

}
