public class App {
    public static void main(String[] args) throws Exception {
        // Creamos la variable tiempo horas para pasar a segundos y viceversa
        double horas = 2;
        double Segundos = 30;


        // Convertimos horas a segundos
        double resultadosegundos = horas * 3600;
        double resultadohoras = Segundos / 3600;

        System.out.println(horas + " horas son " + resultadosegundos + " segundos.");
        System.out.println(Segundos + " segundos son " + resultadohoras + " horas.");
        

    }
}
