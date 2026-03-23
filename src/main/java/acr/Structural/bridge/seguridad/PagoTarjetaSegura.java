package acr.Structural.bridge.seguridad;

public class PagoTarjetaSegura implements IPagoTarjeta {
    @Override
    public void realizarPago() {
        System.out.println("Pago realizado CON seguridad");
    }
}
