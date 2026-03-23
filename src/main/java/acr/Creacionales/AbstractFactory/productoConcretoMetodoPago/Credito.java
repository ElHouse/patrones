package acr.Creacionales.AbstractFactory.productoConcretoMetodoPago;

import acr.Creacionales.AbstractFactory.productoMetodoPago.MetodoPago;

public class Credito implements MetodoPago {
    @Override
    public String hacerPago() {
        return "Pago cargado a Credito!";
    }
}
