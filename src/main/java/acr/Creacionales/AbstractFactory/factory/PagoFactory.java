package acr.Creacionales.AbstractFactory.factory;

import acr.Creacionales.AbstractFactory.AbstractFactory;
import acr.Creacionales.AbstractFactory.Marker;
import acr.Creacionales.AbstractFactory.productoConcretoMetodoPago.Credito;
import acr.Creacionales.AbstractFactory.productoConcretoMetodoPago.Debito;
import acr.Creacionales.AbstractFactory.productoMetodoPago.MetodoPago;

import static acr.Creacionales.AbstractFactory.productoConcretoMetodoPago.MetodosPago.CREDITO;
import static acr.Creacionales.AbstractFactory.productoConcretoMetodoPago.MetodosPago.DEBITO;

public class PagoFactory implements AbstractFactory<MetodoPago> {

    @Override
    public MetodoPago crear(Marker type) {

        return switch (type){
            case CREDITO -> new Credito();
            case DEBITO -> new Debito();
            default -> throw new RuntimeException();
        };
    }
}
