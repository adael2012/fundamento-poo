class Camion extends Vehiculo {

    private double carga;

    public Camion(String marca, String modelo, double carga) {
        super(marca, modelo);
        this.carga = carga;
    }

    @Override
    public void arrancar() {
        System.out.println("El camion arranco con sistema de aire.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("===== CAMION =====");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Carga: " + carga + " toneladas");
        System.out.println("Velocidad: " + getVelocidad() + " km/h");
    }
}