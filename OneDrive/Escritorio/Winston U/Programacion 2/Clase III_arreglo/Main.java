public class Main {
    public static void main(String[] args) {
        //arreglos
        int[] numeros ={1, 2, 3, 4, 5};
        int suma = 0;

        // Reocorrer el arreglo
        for (int i =0; i< numeros.length; i++){
            suma += numeros[i];
        }
        System.out.println("La suma de los elementos desde el For es " + suma);

        suma = 0;
        // Recorrer el arreglo - ForEach
        for(int numero : numeros){
            suma += numero;
        }

        System.out.println("La suma de los elementos desde el ForEach es " + suma);

        //ForEach
        String[] nombres = {"Ana", "Luis", "Carlos", "María", "Pedro"};

        for (String nombre : nombres){
            System.out.println("Nombre: "+nombre);
        }

    }
}
