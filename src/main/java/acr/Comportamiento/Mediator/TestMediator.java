package acr.Comportamiento.Mediator;

public class TestMediator {

    Cliente1 cliente1;
    Cliente2 cliente2;

    public TestMediator() {
        MediatorImpl mediator = new MediatorImpl();
        cliente1 = new Cliente1(mediator);
        cliente2 = new Cliente2(mediator);
        mediator.setCliente1(cliente1);
        mediator.setCliente2(cliente2);
    }

    public static void main(String[] args) {


        TestMediator testMediator = new TestMediator();
        testMediator.cliente1.send("Hola");
        testMediator.cliente2.send("Holi!!");
    }


}
