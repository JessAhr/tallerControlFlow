import java.util.Scanner;

public class facturacionSupermercado {
    public static void facturacion(){
        Scanner sc = new Scanner(System.in);

        System.out.println("CALCULADORA DE DESCUENTO");

        //Valor de la compra antes de descuento
        System.out.println("Valor total de la compra: ");
        double valorCompra = sc.nextDouble();
        sc.nextDouble();

        //cantidad de productos
        System.out.println("¿Cuantos productos compro? ");
        int cantProductos = sc.nextInt();
        sc.nextInt();

        //confirmacion de membrecia
        System.out.println("¿El cliente tiene membrecia? (false/true) ");
        boolean tipoCliente= sc.nextBoolean();
        sc.nextBoolean();

        double totalFinal = valorCompra;

        if (tipoCliente == true){
            totalFinal = totalFinal * 0.90;

        }
        if (cantProductos > 10){
            totalFinal = totalFinal * 0.95;

        }

        System.out.printf("El total a pagar es: $%.2f%n", totalFinal);




    }


}
