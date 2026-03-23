package acr.Structural.adapter;

public class TestAdapter {


    public static void main(String[] args) {


        PagoTarjeta pagoTarjeta = new PagoTarjeta();
        pagoTarjeta.pago("MuySeguro");
        pagoTarjeta.pago("BajoSeguro");
        pagoTarjeta.pago("NoSeguroBasico");
        pagoTarjeta.pago("NoSeguroAvanzado");
    }

}
