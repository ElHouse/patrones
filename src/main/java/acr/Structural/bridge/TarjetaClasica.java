package acr.Structural.bridge;

import acr.Structural.bridge.seguridad.IPagoTarjeta;
import acr.Structural.bridge.seguridad.TarjetaCredito;

public class TarjetaClasica extends TarjetaCredito {

    protected TarjetaClasica(IPagoTarjeta iPagoTarjeta) {
        super(iPagoTarjeta);
    }

    @Override
    public void realizarPago() {
        super.iPagoTarjeta.realizarPago();
    }
}
