package ejercicio3;

public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    // Comportamiento que debe ser especializado por las subclases
    public abstract double calcularSueldo();

    public String getNombre() {
        return nombre;
    }
}