package acr.Comportamiento.State;

import acr.Comportamiento.State.estados.Silencio;
import acr.Comportamiento.State.estados.Vibracion;

public class TestState {


    public static void main(String[] args) {
        MobileAlertStateContext context = new MobileAlertStateContext();
        context.alert();
        context.alert();

        context.setEstadoActual(new Vibracion());
        context.alert();
        context.alert();


        context.setEstadoActual(new Silencio());
        context.alert();
        context.alert();
    }


}
