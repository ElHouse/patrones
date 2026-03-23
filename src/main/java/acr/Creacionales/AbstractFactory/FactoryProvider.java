package acr.Creacionales.AbstractFactory;

import acr.Creacionales.AbstractFactory.factory.PagoFactory;
import acr.Creacionales.AbstractFactory.factory.TarjetaFactory;
import acr.Creacionales.AbstractFactory.factory.TipoFabrica;
 import acr.Creacionales.AbstractFactory.productoConcretoMetodoPago.MetodosPago;
import acr.Creacionales.AbstractFactory.productoMetodoPago.MetodoPago;
import acr.Creacionales.AbstractFactory.productoTarjeta.TarjetaCredito;

import static acr.Creacionales.AbstractFactory.productoConcretoTarjeta.Tarjetas.VISA;

public class FactoryProvider {


    public static AbstractFactory crearFactory(TipoFabrica tipoFabrica) {

        //TODO mejorar este ejemplo
        return switch (tipoFabrica) {
            case PAGO -> new PagoFactory();
            case TARJETA -> new TarjetaFactory();
        };
    }

    public static void main(String[] args) {

        TarjetaFactory tarjetaCreditoFactory = (TarjetaFactory) crearFactory(TipoFabrica.TARJETA);

        TarjetaCredito visa = tarjetaCreditoFactory.crear(VISA);
        System.out.println(visa.getNumeroTarjeta() + "  - " + visa.getTipoTarjeta());

        AbstractFactory pagoFactory = crearFactory(TipoFabrica.PAGO);
        MetodoPago debito = (MetodoPago) pagoFactory.crear(MetodosPago.DEBITO);
        System.out.println(debito.hacerPago());


    }

}
