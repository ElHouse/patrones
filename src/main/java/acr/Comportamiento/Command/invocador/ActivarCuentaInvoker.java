package acr.Comportamiento.Command.invocador;

import acr.Comportamiento.Command.comandos.Command;

public class ActivarCuentaInvoker {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void run() {
        command.execute();
    }

}
