package ejercicio2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- EJERCICIO 2: Figuras Geométricas ---");
        
        // Tarea: Crear un array de figuras 
        // Se utiliza el tipo Figura (Upcasting / Generalización)
        ArrayList<Figura> figuras = new ArrayList<>();
        figuras.add(new Circulo("Círculo A", 5.0));
        figuras.add(new Rectangulo("Rectángulo B", 10.0, 4.0));
        figuras.add(new Circulo("Círculo C", 3.5));

        // Tarea: Mostrar el área de cada una usando polimorfismo 
        for (Figura figura : figuras) {
            // La llamada a calcularArea() es dinámica y se resuelve en tiempo de ejecución
            // (Polimorfismo)
            double area = figura.calcularArea();
            System.out.printf("%s (%s) - Área: %.2f%n", 
                                figura.getNombre(), 
                                figura.getClass().getSimpleName(), 
                                area);
        }
    }
}