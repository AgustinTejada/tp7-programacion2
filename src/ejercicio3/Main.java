package ejercicio3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- EJERCICIO 3: Empleados y Polimorfismo ---");
        
        // Lista de empleados (Upcasting) 
        ArrayList<Empleado> nomina = new ArrayList<>();
        nomina.add(new EmpleadoPlanta("Juan Pérez", 3000.0, 500.0));
        nomina.add(new EmpleadoTemporal("Ana Gómez", 15.0, 160));
        nomina.add(new EmpleadoPlanta("Luis Velez", 4500.0, 1200.0));
        nomina.add(new EmpleadoTemporal("María Díaz", 12.0, 180));

        System.out.println("Nómina y Cálculo de Sueldos:");
        for (Empleado emp : nomina) {
            // Tarea: Invocar calcularSueldo() polimórficamente 
            double sueldo = emp.calcularSueldo(); 
            
            // Tarea: usar instanceof para clasificar 
            String tipo;
            if (emp instanceof EmpleadoPlanta) {
                tipo = "Planta (Fijo)";
            } else if (emp instanceof EmpleadoTemporal) {
                tipo = "Temporal (Horas)";
            } else {
                tipo = "Desconocido";
            }
            
            System.out.printf("  %s (%s): $%.2f%n", emp.getNombre(), tipo, sueldo);
        }
    }
}