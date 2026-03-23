package acr.Comportamiento.Interpreter;

public class TerminalExpresion implements Expresion {

    private String text;

    public TerminalExpresion(String text) {
        this.text = text;
    }

    @Override
    public boolean evaluar(String context) {
        return context.contains(text);
    }
}
