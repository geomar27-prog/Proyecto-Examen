import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        int opcion = 0;
        do{
            //Opciones del menú
         System.out.println("------ Menú Examen------");
         System.out.println("1. Sistema de Gestión de Calificaciones");
         System.out.println("2. Manejo de Excepciones en Operaciones Bancarias");
         System.out.println("3. Sistema de Empleados con Herencia");
         System.out.println("4. Análisis de Datos con Arreglos y Bucles");
         System.out.println("5. Salir");
         opcion = lectura.nextInt();
        
            switch (opcion) {
             case 1:
                Ejercicio1.ejecutar();
                break;
             case 2:
        
             break;

             case 3:

             break;

             case 4:
        
             break;
             
             case 5:
                System.out.println("Gracias por utilizar el sistema ");
             break;

              default:
             System.out.println("Opcion invalida. Intente nuevamente.");
             break;
            }  
        } while(opcion != 5);
        lectura.close();
    }
}