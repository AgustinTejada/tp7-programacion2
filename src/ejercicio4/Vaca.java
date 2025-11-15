package ejercicio4;

// Clase hija que hereda de Animal
public class Vaca extends Animal {
    public Vaca(String nombre) {
        super(nombre);
    }

    @Override 
    public void hacerSonido() {
        System.out.println("hace: ¡Muuuuu!");
    }
}