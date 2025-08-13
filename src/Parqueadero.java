
    import java.util.Scanner;

    public class Parqueadero {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Precios base por tipo de vehículo
            double precioAuto = 5000;
            double precioMoto = 3000;
            double precioBicicleta = 1000;

            System.out.println("=== CONTROL DE ACCESO PARQUEADERO ===");

            // Tipo de vehículo
            System.out.print("Ingrese el tipo de vehículo (auto/moto/bicicleta): ");
            String tipoVehiculo = sc.nextLine().toLowerCase();

            // Hora de llegada
            System.out.print("Ingrese la hora de llegada (formato 24h, solo hora): ");
            int horaLlegada = sc.nextInt();

            double costo = 0;

            // Asignar costo según el tipo de vehículo
            switch (tipoVehiculo) {
                case "auto":
                    costo = precioAuto;
                    break;
                case "moto":
                    costo = precioMoto;
                    break;
                case "bicicleta":
                    costo = precioBicicleta;
                    break;
                default:
                    System.out.println("Tipo de vehículo no válido.");
                    sc.close();
                    return; // salir del programa
            }

            // Recargo del 20% si llega después de las 20:00 (8 pm)
            if (horaLlegada >= 20) {
                costo *= 1.20; // aumento del 20%
            }

            // Mostrar resultado
            System.out.printf("El costo total de parqueo es: $%.2f%n", costo);

            sc.close();
        }
    }

