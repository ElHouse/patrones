package acr.Comportamiento.Strategy;

public class TestStrategy {

    //TODO: validar la otrogragia de stragy

    public static void main(String[] args) {
        ContextoTextStragey mayus = new ContextoTextStragey(new MayusculaCambiaTextStragety());
        mayus.cambiarTexto("holi");
        ContextoTextStragey minus = new ContextoTextStragey(new MinusculasCambiaTextStragety());
        minus.cambiarTexto("HOLA");
    }

}
