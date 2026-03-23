package acr.Comportamiento.Strategy;

public class ContextoTextStragey {


    private final CambiaTextStragety cambiaTextStragety;

    public ContextoTextStragey(CambiaTextStragety textStragety){
        this.cambiaTextStragety = textStragety;
    }

    public void cambiarTexto(String texto){
        this.cambiaTextStragety.cambiar(texto);
    }


}
