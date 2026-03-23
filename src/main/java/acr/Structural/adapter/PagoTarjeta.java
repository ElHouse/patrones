package acr.Structural.adapter;

import acr.Structural.adapter.pagoSeguro.Pago;

public class PagoTarjeta implements Pago {

    private Adapter adapter;


    @Override
    public void pago(String tipo) {
        if (tipo.equals("MuySeguro")) {
            adapter = new Adapter("MuySeguro");
            adapter.pago("MuySeguro");
        } else if (tipo.equals("BajoSeguro")) {
            adapter = new Adapter("BajoSeguro");
            adapter.pago("BajoSeguro");
        } else if (tipo.equals("NoSeguroBasico")) {
            System.out.println("Pago hecho no seguro basico");
        } else if (tipo.equals("NoSeguroAvanzado")) {
            System.out.println("Pago hecho no seguro avanzado");
        }
    }
}
