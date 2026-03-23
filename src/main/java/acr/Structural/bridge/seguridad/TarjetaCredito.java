package acr.Structural.bridge.seguridad;

public abstract class TarjetaCredito {

    protected IPagoTarjeta iPagoTarjeta;

    protected TarjetaCredito(IPagoTarjeta iPagoTarjeta) {
        this.iPagoTarjeta = iPagoTarjeta;
    }

    protected abstract void realizarPago();

}
