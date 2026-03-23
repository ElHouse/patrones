package acr.Creacionales.AbstractFactory.productoConcretoTarjeta;

import acr.Creacionales.AbstractFactory.productoTarjeta.TarjetaCredito;

public class Visa implements TarjetaCredito {

    @Override
    public String getTipoTarjeta() {
        return "Visa";
    }

    @Override
    public String getNumeroTarjeta() {
        return "VISA-6789-0000-1234";
    }
}
