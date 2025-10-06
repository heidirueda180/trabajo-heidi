package tarea1;

public class tarea1Main {
    public static void main(String[] args) {
        // Profesor 1
        tarea1 prof1 = new tarea1("Laura Méndez", "Matemáticas", 10);
        prof1.mostrarInformacion();
        System.out.println("¿Es experimentado? " + prof1.esExperimentado());
        System.out.println();

        // Profesor 2
        tarea1 prof2 = new tarea1("Carlos Ruiz", "Historia", 4);
        prof2.mostrarInformacion();
        System.out.println("¿Es experimentado? " + prof2.esExperimentado());
        System.out.println();

        // Profesor 3
        tarea1 prof3 = new tarea1("Ana Torres", "Inglés", 8);
        prof3.mostrarInformacion();
        System.out.println("Cambiando materia a Literatura...");
        prof3.cambiarMateria("Literatura");
        prof3.mostrarInformacion();
        System.out.println("¿Es experimentado? " + prof3.esExperimentado());
    }
}
