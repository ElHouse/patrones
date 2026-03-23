package acr.Creacionales.Prototype;

public interface PrototypeCoche extends Cloneable {

    void getMarca();

    PrototypeCoche clone() throws CloneNotSupportedException;

}
