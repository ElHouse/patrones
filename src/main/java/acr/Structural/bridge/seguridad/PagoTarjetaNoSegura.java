package acr.Structural.bridge.seguridad;

public class PagoTarjetaNoSegura implements IPagoTarjeta {
    @Override
    public void realizarPago() {
        System.out.println("Pago realizado SIN seguridad");
    }
}
