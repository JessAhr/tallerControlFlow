import java.util.Scanner;

class Doctor {
    String nombre;
    String especialidad;

    Doctor(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }
}

public class veterinaria {

    public static void tiposMascotas() {
        // array de doctores con especialidad
        Doctor[] doctores = {
                new Doctor("Dr. Pérez", "perro"),
                new Doctor("Dra. Gómez", "gato"),
                new Doctor("Dr. Torres", "ave"),
                new Doctor("Dra. López", "conejo"),
                new Doctor("Dra. Díaz", "salvaje")
        };

        Scanner sc = new Scanner(System.in);

        // inicio
        System.out.println("Clasificación de mascotas y asignación de veterinario");

        // tipo de mascota
        System.out.print("¿Qué tipo de animal es la mascota? (perro, gato, etc.): ");
        String tipoMascota = sc.nextLine().toLowerCase();

        System.out.print("¿Cuántos años tiene la mascota?: ");
        int edadMascota = sc.nextInt();

        boolean encontrado = false;
        for (Doctor doc : doctores) {
            if (doc.especialidad.equals(tipoMascota)) {
                System.out.println("Doctor asignado: " + doc.nombre + " (Especialista en " + doc.especialidad + ")");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No hay doctor especializado para esa mascota.");
        }

        if (edadMascota > 5) {
            System.out.println("Se recomienda una vacunación adicional.");
        }
    }

    // MAIN para ejecutar el método
    public static void main(String[] args) {
        tiposMascotas();
    }
}

