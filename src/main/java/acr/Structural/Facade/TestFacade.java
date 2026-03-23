package acr.Structural.Facade;

public class TestFacade {

    public static void main(String[] args) {
        VentaEntradas ventaEntradas = new VentaEntradas();


        ventaEntradas.mostrarBasica();
        ventaEntradas.mostrarVip();
        ventaEntradas.mostrarPremier();

    }

}
