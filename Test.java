public class Test {


    public static void main(String[] args) {

        Buffer<Paziente> buffer;
        Produttore prod;
        Consumatore cons;

        buffer=new Buffer<Paziente>(1);
        prod=new Produttore(buffer, 1000);
        cons=new Consumatore(buffer, 1000);


        Thread consumator=new Thread(cons);
        Thread producer=new Thread(prod);


        producer.start();
        consumator.start();

    }
}