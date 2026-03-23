package acr.Structural.adapter.pagoSeguro;

public class TarjetaPocoSegura implements PagoSeguro {
    @Override
    public void pagoMuySeguro() {
    }

    @Override
    public void pagoPocoSeguro() {
        System.out.println("Pago hecho con seguridad MINIMA");
    }
}
