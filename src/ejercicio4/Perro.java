package ejercicio4;

// Clase Perro que hereda de Animal
public class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    @Override 
    public void hacerSonido() {
        System.out.println("ladra: ¡Guau guau!");
    }
}