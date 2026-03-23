package acr.Creacionales.Builder;

public class BuilderTest {


    public static void main(String[] args) {

        Tarjeta tarjeta = new Tarjeta.BuilderTarjeta("1234-4567-7898-0001")
                .name("Nombre ")
                .code("123")
                .expire("24/52")
                .build();


        Tarjeta tarjeta2 = new Tarjeta.BuilderTarjeta("1234-4567-7898-0001")
                 .build();


        System.out.println(tarjeta);
        System.out.println(tarjeta2); 

    }

}
