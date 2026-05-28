public class Main {

    public static void main(String[] args) {

        Carro carro1 = new Carro("Toyota", "Corolla", 4);
        Moto moto1 = new Moto("Yamaha", "R6", true);
        Camion camion1 = new Camion("Volvo", "FH16", 20);

        carro1.arrancar();
        carro1.acelerar(60);
        carro1.frenar(20);
        carro1.mostrarInformacion();

        System.out.println();

        moto1.arrancar();
        moto1.acelerar(100);
        moto1.frenar(40);
        moto1.mostrarInformacion();

        System.out.println();

        camion1.arrancar();
        camion1.acelerar(80);
        camion1.frenar(30);
        camion1.mostrarInformacion();
    }
}