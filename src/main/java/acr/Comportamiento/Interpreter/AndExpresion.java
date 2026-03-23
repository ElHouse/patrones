package acr.Comportamiento.Interpreter;

public class AndExpresion implements Expresion {

    private final Expresion expresion1;
    private final Expresion expresion2;

    public AndExpresion(Expresion e1, Expresion e2) {
        this.expresion1 = e1;
        this.expresion2 = e2;
    }


    @Override
    public boolean evaluar(String context) {
        return expresion1.evaluar(context) && expresion2.evaluar(context);
    }


}


