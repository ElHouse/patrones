package acr.Structural.adapter.pagoSeguro;

public class TarjetaSegura implements PagoSeguro {
    @Override
    public void pagoMuySeguro() {
        System.out.println("Pago hecho con seguridad maxima");
    }

    @Override
    public void pagoPocoSeguro() {

    }
}
