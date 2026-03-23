package acr.Structural.adapter;

import acr.Structural.adapter.pagoSeguro.Pago;
import acr.Structural.adapter.pagoSeguro.PagoSeguro;
import acr.Structural.adapter.pagoSeguro.TarjetaPocoSegura;
import acr.Structural.adapter.pagoSeguro.TarjetaSegura;

public class Adapter implements Pago {

    PagoSeguro pagoSeguro;

    public Adapter(String tipo) {
        if (tipo.equals("MuySeguro")) {
            pagoSeguro = new TarjetaSegura();
        } else if (tipo.equals("BajoSeguro")) {
            pagoSeguro = new TarjetaPocoSegura();
        }
    }

    @Override
    public void pago(String tipo) {
        if (tipo.equals("MuySeguro")) {
            pagoSeguro.pagoMuySeguro();
        } else if (tipo.equals("BajoSeguro")) {
            pagoSeguro.pagoPocoSeguro();
        }
    }
}
