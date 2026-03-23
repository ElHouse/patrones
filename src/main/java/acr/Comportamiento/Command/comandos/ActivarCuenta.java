package acr.Comportamiento.Command.comandos;

public class ActivarCuenta implements Command {

    private final ComandosActivarCuenta comandosActivarCuenta;

    public ActivarCuenta(ComandosActivarCuenta comandos) {
        this.comandosActivarCuenta = comandos;
    }

    @Override
    public void execute() {
        this.comandosActivarCuenta.mandarPinPorSMS();
        this.comandosActivarCuenta.mandarPinPorEmail();
        this.comandosActivarCuenta.activada();
    }
}
