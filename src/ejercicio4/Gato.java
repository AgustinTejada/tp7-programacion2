package ejercicio4;

// Clase Gato que hereda de Animal
public class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    // Sobrescritura con @Override 
    @Override 
    public void hacerSonido() {
        System.out.println("maúlla: Miau miau.");
    }
}