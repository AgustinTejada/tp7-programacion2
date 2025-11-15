package ejercicio3;

// Clase que representa a un empleado de planta
public class EmpleadoPlanta extends Empleado {
    private double sueldoBase;
    private double bonoAntiguedad;

    public EmpleadoPlanta(String nombre, double sueldoBase, double bonoAntiguedad) {
        super(nombre);
        this.sueldoBase = sueldoBase;
        this.bonoAntiguedad = bonoAntiguedad;
    }

    // Implementación del método abstracto para calcular el sueldo
    @Override
    public double calcularSueldo() {
        return sueldoBase + bonoAntiguedad;
    }
}