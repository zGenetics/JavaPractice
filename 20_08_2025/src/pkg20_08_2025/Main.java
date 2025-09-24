package pkg20_08_2025;

// Clase base o superclase
class Animal {
    String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
}

// Clase derivada o subclase que hereda de Animal
class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre);  // Llamamos al constructor de la superclase
    }

    // Sobrescribimos el método hacerSonido
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau Guau");
    }
}

// Clase principal para probar
public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal("Animal genérico");
        System.out.println(animal.nombre);  // Salida: El animal hace un sonido
        animal.hacerSonido();
        
        Perro perro = new Perro("Firulais");
        perro.hacerSonido();   // Salida: Firulais dice: Guau Guau
        System.out.println("Clase padre de perro: " + perro.getClass().getSuperclass().getSimpleName());
    }
}
