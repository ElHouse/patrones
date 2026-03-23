package acr.Comportamiento.State.estados;

import acr.Comportamiento.State.MobileAlertStateContext;

public class Sonido implements TelefonoEstadoAlerta {
    @Override
    public void alert(MobileAlertStateContext context) {
        System.out.println("Sonido ring");
    }
}

