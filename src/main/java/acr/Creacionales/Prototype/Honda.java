package acr.Creacionales.Prototype;

public class Honda implements PrototypeCoche {

   public String marca;

    @Override
    public void getMarca() {
        System.out.println("ES UN HONDA");
    }

    @Override
    public PrototypeCoche clone() throws CloneNotSupportedException {
        System.out.println("CLONANDO - HONDA");
        return (Honda) super.clone();
    }
}
