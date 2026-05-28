class Carro extends Vehiculo {

    private int puertas;

    public Carro(String marca, String modelo, int puertas) {
        super(marca, modelo);
        this.puertas = puertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El carro encendio con llave electrónica.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("===== CARRO =====");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Puertas: " + puertas);
        System.out.println("Velocidad: " + getVelocidad() + " km/h");
    }
}