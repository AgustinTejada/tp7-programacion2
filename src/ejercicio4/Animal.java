package ejercicio4;

// Clase padre
public class Animal {
    protected String nombre;
    
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // Método para hacer sonido
    public void hacerSonido() {
        System.out.println("El animal hace un sonido genérico.");
    }

    // Método para describir el animal
    public void describirAnimal() {
        System.out.print(nombre + " es un " + this.getClass().getSimpleName() + " y ");
    }
}