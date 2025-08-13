
    import java.util.Scanner;

    public class tiendaRopa {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Precios base por tipo de prenda
            double precioCamisa = 25000;
            double precioPantalon = 40000;
            double precioChaqueta = 80000;

            System.out.println("=== PROMOCIONES TIENDA DE ROPA ===");

            // Tipo de prenda
            System.out.print("Ingrese el tipo de prenda (camisa/pantalon/chaqueta): ");
            String tipoPrenda = sc.nextLine().toLowerCase();

            // Cantidad de prendas
            System.out.print("Ingrese la cantidad de prendas: ");
            int cantidad = sc.nextInt();

            double precioUnitario = 0;

            // Asignar precio según el tipo de prenda
            switch (tipoPrenda) {
                case "camisa":
                    precioUnitario = precioCamisa;
                    break;
                case "pantalon":
                    precioUnitario = precioPantalon;
                    break;
                case "chaqueta":
                    precioUnitario = precioChaqueta;
                    break;
                default:
                    System.out.println("Tipo de prenda no válido.");
                    sc.close();
                    return; // salir del programa
            }

            // Calcular total
            double total = precioUnitario * cantidad;

            // Aplicar descuento del 15% si compra más de 5 unidades
            if (cantidad > 5) {
                total *= 0.85; // descuento del 15%
            }

            // Mostrar resultado
            System.out.printf("El total a pagar es: $%.2f%n", total);

            sc.close();
        }
    }


