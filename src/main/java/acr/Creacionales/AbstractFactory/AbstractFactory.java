package acr.Creacionales.AbstractFactory;

public interface AbstractFactory<T> {

    T crear(Marker type);

}
