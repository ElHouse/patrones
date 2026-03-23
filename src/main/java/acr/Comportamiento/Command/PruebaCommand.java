package acr.Comportamiento.Command;

import acr.Comportamiento.Command.comandos.ActivarCuenta;
import acr.Comportamiento.Command.comandos.ComandosActivarCuenta;
import acr.Comportamiento.Command.comandos.DesctivarCuenta;
import acr.Comportamiento.Command.invocador.ActivarCuentaInvoker;

public class PruebaCommand {

    private final ComandosActivarCuenta comandosActivarCuenta = new ComandosActivarCuenta();
    ActivarCuenta activarCuenta = new ActivarCuenta(comandosActivarCuenta);
    DesctivarCuenta desctivarCuenta = new DesctivarCuenta(comandosActivarCuenta);
    ActivarCuentaInvoker invoker = new ActivarCuentaInvoker();

    public void activarCuenta() {
        invoker.setCommand(activarCuenta);
        invoker.run();
    }

    public void desactivarCuenta() {
        invoker.setCommand(desctivarCuenta);
        invoker.run();
    }

    public static void main(String[] args) {
        PruebaCommand pruebaCommand = new PruebaCommand();

        pruebaCommand.activarCuenta();
        System.out.println("*--------------------------------*");
        pruebaCommand.desactivarCuenta();

    }

}
