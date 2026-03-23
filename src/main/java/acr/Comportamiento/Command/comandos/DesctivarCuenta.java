package acr.Comportamiento.Command.comandos;

public class DesctivarCuenta implements Command {

    private final ComandosActivarCuenta comandosActivarCuenta;

    public DesctivarCuenta(ComandosActivarCuenta comandos) {
        this.comandosActivarCuenta = comandos;
    }

    @Override
    public void execute() {
        this.comandosActivarCuenta.mandarPinPorSMS();
        this.comandosActivarCuenta.mandarPinPorEmail();
        this.comandosActivarCuenta.desactivada();
    }
}
