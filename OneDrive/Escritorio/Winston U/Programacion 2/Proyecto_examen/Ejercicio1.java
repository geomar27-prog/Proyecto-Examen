public class Ejercicio1 {
    public static void ejecutar() {

        // Arreglo de estudiantes
        Estudiante[] estudiantes = new Estudiante[3];

        estudiantes[0] = new Estudiante(
                "Brandon Mayorga",
                1001,
                new double[]{80, 75, 90}
        );

        estudiantes[1] = new Estudiante(
                "Maricruz López",
                1002,
                new double[]{55, 60, 50}
        );

        estudiantes[2] = new Estudiante(
                "Karol Hernández",
                1003,
                new double[]{95, 88, 92}
        );

        int aprobados = 0;
        int reprobados = 0;

        // Recorrido usando foreach
        for (Estudiante estudiante : estudiantes) {

            estudiante.mostrarInformacion();

            if (estudiante.aprueba()) {
                aprobados++;
            } else {
                reprobados++;
            }
        }

        System.out.println("RESUMEN FINAL");
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
    }
    
}
