import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        //sumar los primeros 10 numeros 
     // int suma= 0;

     //   for (int i=1; i<=10; i++ ){
     //     suma += i;
     // System.out.println("La suma de los primeros 10 números es: "+ suma);

        //entrada de datos desde teclado
       // Scanner lectura = new Scanner(System.in); //Instancia un objeto

        //System.out.println("Ingresa tu nombre");
        //String nombre = lectura.nextLine();
        //System.out.println("Hola " + nombre);
        //lectura.close();
        
        //sumar los primeros N numeros 
        Scanner lectura =new Scanner(System.in);
        System.out.println(" Favor ingresar el numero de la serie: ");
        int numero = lectura.nextInt();
        int suma = 0;

        for(int i = 1; i<= numero; i++){
            suma +=i;
        }
        System.out.println("La suma de los números del 1 al " + numero + " es: " +suma);
        lectura.close();
    }
 }
