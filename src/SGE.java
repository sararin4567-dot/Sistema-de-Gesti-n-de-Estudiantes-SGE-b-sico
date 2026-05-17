import java.util.ArrayList;
import java.util.Scanner;

public class SGE {

    // Lista donde se almacenan los estudiantes
    static ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();

    // Variable contador para generar IDs
    static int contador = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Variable bandera para controlar la salida del sistema
        boolean banderaSalir = false;

        // Ciclo principal del sistema
        while (!banderaSalir) {

            mostrarMenu();

            int opcion = 0;

            // Validación de entrada
            try {

                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();

            } catch (Exception e) {

                System.out.println("Error: Debe ingresar un número.");
                sc.nextLine();
                continue;
            }

            switch (opcion) {

                case 1:

                    agregarEstudiante(sc);

                break;

                case 2:

                    mostrarEstudiantes();

                break;

                case 3:

                    buscarEstudiante(sc);

                break;

                case 4:

                    banderaSalir = true;

                    System.out.println("Saliendo del sistema...");

                break;

                default:

                    System.out.println("Opción inválida.");

                break;
            }
        }

        sc.close();
    }

    // Método para mostrar el menú principal
    public static void mostrarMenu() {

        System.out.println("\n===== SISTEMA DE GESTIÓN DE ESTUDIANTES =====");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Mostrar estudiantes");
        System.out.println("3. Buscar estudiante por ID");
        System.out.println("4. Salir");
    }

    // Método para agregar estudiantes
    public static void agregarEstudiante(Scanner sc) {

        contador++;

        sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        int edad = 0;

        // Validación de edad
        while (true) {

            try {

                System.out.print("Edad: ");
                edad = sc.nextInt();
                break;

            } catch (Exception e) {

                System.out.println("Error: Ingrese una edad válida.");
                sc.nextLine();
            }
        }

        sc.nextLine();

        System.out.print("Carrera: ");
        String carrera = sc.nextLine();

        // Crear objeto estudiante
        Estudiante e = new Estudiante(contador, nombre, edad, carrera);

        // Agregar estudiante a la lista
        listaEstudiantes.add(e);

        System.out.println("Estudiante agregado correctamente.");
    }

    // Método para mostrar estudiantes
    public static void mostrarEstudiantes() {

        // Verificar si la lista está vacía
        if (listaEstudiantes.isEmpty()) {

            System.out.println("No hay estudiantes registrados.");

        } else {

            System.out.println("\n===== LISTA DE ESTUDIANTES =====");

            // Recorrer lista usando ciclo for
            for (Estudiante est : listaEstudiantes) {

                est.mostrarDatos();
            }
        }
    }

    // Método para buscar estudiante por ID
    public static void buscarEstudiante(Scanner sc) {

        int idBuscar = 0;

        // Validar entrada numérica
        try {

            System.out.print("Ingrese ID a buscar: ");
            idBuscar = sc.nextInt();

        } catch (Exception e) {

            System.out.println("Error: Debe ingresar un número.");
            sc.nextLine();
            return;
        }

        boolean encontrado = false;

        // Recorrer lista para buscar coincidencia
        for (Estudiante est : listaEstudiantes) {

            if (est.id == idBuscar) {

                System.out.println("\n===== ESTUDIANTE ENCONTRADO =====");

                est.mostrarDatos();

                encontrado = true;
            }
        }

        // Validar si no fue encontrado
        if (!encontrado) {

            System.out.println("Estudiante no encontrado.");
        }
    }
}