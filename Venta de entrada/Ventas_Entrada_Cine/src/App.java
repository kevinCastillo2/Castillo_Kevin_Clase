
import java.util.Scanner;
import Biblioteca.Entradas;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio de cada entrada: ");
        double precio = sc.nextDouble();

        double subtotal = Entradas.calcularSubtotal(entradas, precio);
        double descuento = Entradas.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = Entradas.calcularPuntos(total);

        Entradas.mostrarTicket(nombre, subtotal, descuento, total, puntos);
    }
}