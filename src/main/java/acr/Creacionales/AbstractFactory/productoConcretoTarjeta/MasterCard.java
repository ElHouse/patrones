package acr.Creacionales.AbstractFactory.productoConcretoTarjeta;

import acr.Creacionales.AbstractFactory.productoTarjeta.TarjetaCredito;

public class MasterCard implements TarjetaCredito {


    @Override
    public String getTipoTarjeta() {
        return "MasterCard";
    }

    @Override
    public String getNumeroTarjeta() {
        return "MASTER-6789-0000-1234";
    }
}
