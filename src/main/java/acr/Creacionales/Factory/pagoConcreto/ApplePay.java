package acr.Creacionales.Factory.pagoConcreto;

import acr.Creacionales.Factory.pago.Pago;

public class ApplePay implements Pago {
    @Override
    public void hacerPago() {
        System.out.println("Pago con ApplePay!");

    }
}
