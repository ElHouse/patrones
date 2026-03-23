package acr.Structural.Facade;

public class VentaEntradas {

    Basica basica = new Basica();
    Premier premier = new Premier();
    Vip vip = new Vip();

    public void mostrarBasica() {
        basica.tipoDeEntrada();
    }

    public void mostrarVip() {
        vip.tipoDeEntrada();
    }

    public void mostrarPremier() {
        premier.tipoDeEntrada();
    }

}
