package acr.Creacionales.Prototype;

public class Ford implements PrototypeCoche {

    public String marca;

    @Override
    public void getMarca() {
        System.out.println("ES UN FORD");
    }

    @Override
    public PrototypeCoche clone() throws CloneNotSupportedException {
        System.out.println("CLONANDO - FORD");
        return (Ford) super.clone();
    }
}
