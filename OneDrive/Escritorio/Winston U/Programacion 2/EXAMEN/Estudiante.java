public class Estudiante {
    private String nombre;
    private int matricula;
    private double[] calificaciones;

 // Constructor
    public Estudiante(String nombre, int matricula, double[] calificaciones) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.calificaciones = calificaciones;
    }
  // Getters
    public String getNombre() {
        return nombre;
    }

    public int getMatricula() {
        return matricula;
    }

    public double[] getCalificaciones() {
        return calificaciones;
    }

    // Calcula el promedio
    public double calcularPromedio() {
        double suma = 0;

        for (double nota : calificaciones) {
            suma += nota;
        }

        return suma / calificaciones.length;
    }

    // Verifica si aprueba
    public boolean aprueba() {
        return calcularPromedio() >= 60;
    }

    // Muestra la información del estudiante
    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);

        System.out.print("Calificaciones: ");
        for (double nota : calificaciones) {
            System.out.print(nota + " ");
        }

        System.out.println("\nPromedio: " + calcularPromedio());

        if (aprueba()) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: REPROBADO");
        }

        System.out.println("--------------------------------");
    }

}
