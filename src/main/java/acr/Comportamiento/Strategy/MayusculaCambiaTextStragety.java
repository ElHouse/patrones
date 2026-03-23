package acr.Comportamiento.Strategy;

public class MayusculaCambiaTextStragety implements CambiaTextStragety {
    @Override
    public void cambiar(String text) {
        System.out.println("Minus> " + text.toUpperCase());
    }
}
