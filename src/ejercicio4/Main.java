package ejercicio4;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- EJERCICIO 4: Animales y Comportamiento ---");
        
        // Tarea: Crear lista de animales (Upcasting) 
        ArrayList<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Marley"));
        animales.add(new Gato("Noah"));
        animales.add(new Vaca("Lola"));
        
        // Tarea: Mostrar sus sonidos con polimorfismo 
        for (Animal a : animales) {
            a.describirAnimal(); 
            // Polimorfismo: el método llamado depende del tipo real del objeto
            a.hacerSonido();     
        }
    }
}