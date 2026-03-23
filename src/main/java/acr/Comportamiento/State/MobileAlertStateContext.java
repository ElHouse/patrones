package acr.Comportamiento.State;

import acr.Comportamiento.State.estados.Sonido;
import acr.Comportamiento.State.estados.TelefonoEstadoAlerta;

public class MobileAlertStateContext {

    private TelefonoEstadoAlerta estadoActual;

    public MobileAlertStateContext() {
        estadoActual = new Sonido();
    }

    public void setEstadoActual(TelefonoEstadoAlerta estadoActual) {
        this.estadoActual = estadoActual;
    }

    public void alert() {
        this.estadoActual.alert(this);
    }


}
