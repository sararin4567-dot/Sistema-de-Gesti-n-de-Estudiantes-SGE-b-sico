public class Estudiante {

    int id;
    String nombre;
    int edad;
    String carrera;

    // Constructor
    public Estudiante(int id, String nombre, int edad, String carrera) {

        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    // Método reutilizable para mostrar datos
    public void mostrarDatos() {

        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
    }
}