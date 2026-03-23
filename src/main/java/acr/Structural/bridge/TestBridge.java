package acr.Structural.bridge;

import acr.Structural.bridge.seguridad.PagoTarjetaNoSegura;
import acr.Structural.bridge.seguridad.PagoTarjetaSegura;

public class TestBridge {

    public static void main(String[] args) {

        TarjetaClasica segura = new TarjetaClasica(new PagoTarjetaSegura());
        TarjetaClasica noSegura = new TarjetaClasica(new PagoTarjetaNoSegura());

        segura.realizarPago();
        noSegura.realizarPago();
    }

}
