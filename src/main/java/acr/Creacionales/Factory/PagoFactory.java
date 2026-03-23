package acr.Creacionales.Factory;

import acr.Creacionales.Factory.pago.Pago;
import acr.Creacionales.Factory.pagoConcreto.ApplePay;
import acr.Creacionales.Factory.pagoConcreto.Paypal;

public class PagoFactory {


    private static Pago buildPago(TipoDePago tipoDePago) {

        return switch (tipoDePago) {
            case PAYPAL -> new Paypal();
            case APPLE_PAY -> new ApplePay();
        };
    }

    public static void main(String[] args) {
        Pago pagoPayPal = buildPago(TipoDePago.PAYPAL);
        Pago pagoApplePay = buildPago(TipoDePago.APPLE_PAY);

        System.out.println("-------------------Primer pago con : ");
        pagoPayPal.hacerPago();
        System.out.println("-------------------Segundo pago con : ");
        pagoApplePay.hacerPago();
    }

}
