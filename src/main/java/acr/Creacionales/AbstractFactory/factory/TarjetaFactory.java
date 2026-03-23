package acr.Creacionales.AbstractFactory.factory;

import acr.Creacionales.AbstractFactory.AbstractFactory;
import acr.Creacionales.AbstractFactory.Marker;
import acr.Creacionales.AbstractFactory.productoTarjeta.TarjetaCredito;
import acr.Creacionales.AbstractFactory.productoConcretoTarjeta.MasterCard;
import acr.Creacionales.AbstractFactory.productoConcretoTarjeta.Visa;

import static acr.Creacionales.AbstractFactory.productoConcretoTarjeta.Tarjetas.MASTERCARD;
import static acr.Creacionales.AbstractFactory.productoConcretoTarjeta.Tarjetas.VISA;

public class TarjetaFactory implements AbstractFactory<TarjetaCredito> {

    @Override
    public TarjetaCredito crear(Marker type) {
        return switch (type) {
            case VISA -> new Visa();
            case MASTERCARD -> new MasterCard();
            default -> throw new RuntimeException();
        };
    }
}
