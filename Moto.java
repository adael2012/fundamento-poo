class Moto extends Vehiculo {

    private boolean deportiva;

    public Moto(String marca, String modelo, boolean deportiva) {
        super(marca, modelo);
        this.deportiva = deportiva;
    }

    @Override
    public void arrancar() {
        System.out.println("La moto arranco con boton de encendido.");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("===== MOTO =====");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Deportiva: " + deportiva);
        System.out.println("Velocidad: " + getVelocidad() + " km/h");
    }
}