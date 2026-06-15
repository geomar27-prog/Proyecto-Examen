import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
          Scanner lectura = new Scanner(System.in);
          int resultado = dividir(10, 0);
          System.out.println("EL resultado de la division es: " + resultado);
          lectura.close();
        }
        catch (ArithmeticException e){
           System.out.println("División por cero. El divisor no puede ser cero");  
        }
        catch (Exception e){
            System.out.println("Error general. Consulte al ADMIN ");
        }
    }
    private static int dividir(int i, int j) {
        return i / j;
    }
}
