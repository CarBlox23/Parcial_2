import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.print("Ingrese la cantidad de horas: ");
        double horas = sc.nextDouble();

        System.out.print("Ingrese la cantidad de segundos: ");
        double segundos = sc.nextDouble();

        // Convertir horas a segundos y segundos a horas
        double resultadoSegundos = horas * 3600;
        double resultadoHoras = segundos / 3600;

        // Mostrar resultados con máximo 2 decimales
        System.out.printf("%.2f horas son exactamente %.2f segundos.%n", horas, resultadoSegundos);
        System.out.printf("%.2f segundos son exactamente %.2f horas.%n", segundos, resultadoHoras);

        
        sc.close(); 
    }
}
