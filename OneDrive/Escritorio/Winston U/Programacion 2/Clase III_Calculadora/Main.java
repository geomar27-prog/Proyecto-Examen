import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     Scanner lectura = new Scanner(System.in);
     int opcion=0;
     
     do {
        System.out.println("Calculadora Simple");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");   
        System.out.println("5. Salir");

        System.out.println("Ingrese la opción que desea");
           System.out.println("Ingrese la opción deseada: ");
            opcion = lectura.nextInt();
 
            // Evaluar la opción seleccionada
            if(opcion >= 1 && opcion <= 4){
                // Procesar solicitud
                System.out.println("Ingrese el primer número");
                double primerNumero = lectura.nextDouble();
 
                System.out.println("Ingrese el segundo número");
                double segundoNumero = lectura.nextDouble();
 
                switch (opcion) {
                    case 1:
                        System.out.println("Resultado: " + (primerNumero + segundoNumero));
                        break;
                    case 2:
                        System.out.println("Resultado: " + (primerNumero - segundoNumero));
                        break;
                    case 3:
                        System.out.println("Resultado: " + (primerNumero * segundoNumero));
                        break;
                    case 4:
                        System.out.println("Resultado: " + (primerNumero / segundoNumero));
                        break;
                }
            }
            else if(opcion == 5){
                System.out.println("Saliendo de la calculadora");
            }
            else {
                System.out.println("Opción no válida. Intente de nuevo.");
            }
     }while (opcion != 5);
        lectura.close();
    }
    
}
