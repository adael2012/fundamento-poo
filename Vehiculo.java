abstract class Vehiculo {

    private String marca;
    private String modelo;
    private int velocidad;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void acelerar(int incremento) {
        velocidad += incremento;
        System.out.println("El vehiculo acelero a " + velocidad + " km/h");
    }

    public void frenar(int decremento) {
        velocidad -= decremento;

        if (velocidad < 0) {
            velocidad = 0;
        }

        System.out.println("El vehiculo redujo su velocidad a " + velocidad + " km/h");
    }

    public abstract void arrancar();

    public abstract void mostrarInformacion();
}