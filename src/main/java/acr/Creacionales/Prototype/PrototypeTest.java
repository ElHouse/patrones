package acr.Creacionales.Prototype;

public class PrototypeTest {


    public static void main(String[] args) throws CloneNotSupportedException {


        PrototypeCoche coche = new Ford();

        coche.getMarca();
        System.out.println(coche);

        PrototypeCoche coche2 = coche.clone();

        coche2.getMarca();
        System.out.println(coche2);

    }


}
