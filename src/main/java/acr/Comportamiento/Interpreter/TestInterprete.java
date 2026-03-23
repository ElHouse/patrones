package acr.Comportamiento.Interpreter;

public class TestInterprete {

    public static void main(String[] args) {
        Expresion cero = new TerminalExpresion("0");
        Expresion uno = new TerminalExpresion("1");

        Expresion or = new OrExpresion(cero, uno);
        Expresion and = new AndExpresion(cero, uno);


        System.out.println(or.evaluar("CERO"));
        System.out.println(or.evaluar("0"));
        System.out.println(and.evaluar("0"));
        System.out.println(and.evaluar("1,0"));
    }



}
