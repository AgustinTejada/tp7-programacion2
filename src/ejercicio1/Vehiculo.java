package ejercicio1;

public class Vehiculo {
    protected String marca;
    protected String modelo;

    // Constructor de la superclase
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Vehículo Base: " + marca + " - " + modelo);
    }
}