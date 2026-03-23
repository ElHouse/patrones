package acr.Comportamiento.Strategy;

public class MinusculasCambiaTextStragety implements CambiaTextStragety{
    @Override
    public void cambiar(String text) {
        System.out.println("Minus> "+text.toLowerCase());
    }
}
