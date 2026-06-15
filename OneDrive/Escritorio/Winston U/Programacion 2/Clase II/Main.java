public class Main {
   public static void main (String[]args){
     //System.out.println("Hola Mundo");
     // Varibles
     String nombre = "Carlos";
     int edad = 22;
     boolean esEstudiente = true;

     //Constante
     final double PI = 3.1415;
     
     // Concatenación
     String mensaje = "Hola, mi nombre es " + nombre + " y tengo " + edad + " años. ";

     //Operador Ternario
     String estado = esEstudiente ? "Sí" : "No";
     
     // Salidas en Consola
     System.out.println(mensaje);
     System.out.println("¿Es estudiante? " + estado);
     System.out.println("El valor de PI es: " + PI);

      //condicional
      int numero = 10;

      if (numero > 0) {
        System.out.println("El numero es positivo");
      } else {
        System.out.println( "El número es negativo");
      }
      //Bucle
      
      
      //Bucle - For
      for(int i =0; i <5; i++){
        System.out.println("El numero desde el FOR es: " +i);
      }

      //Bucle - While
      int contador = 0;
      while (contador < 5) {
        System.out.println("El numero desde el WHILE es: " + contador);
      }
      // Bucle - Do While
      int valor = 5;
      do {
        System.out.println("El numero desde el DOWHILE es " + valor);
      } while (valor < 5);

      //Metodos
      int resultado = sumar(5, 3);
      System.out.println("El resultado de la suma es " + resultado);
  }
      // Metodo Personalizado
      public static int sumar(int primerNumero, int segundoNumero){
          return primerNumero + segundoNumero;
    } 
  }