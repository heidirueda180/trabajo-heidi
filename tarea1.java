package tarea1;

public class tarea1 {

    String nombre;
    String materia;
    int experiencia; // en años

    public tarea1(String nombre, String materia, int experiencia) {
        this.nombre = nombre;
        this.materia = materia;
        this.experiencia = experiencia;
    }

    public void mostrarInformacion() {
        System.out.println("Profesor: " + nombre + ", Materia: " + materia + ", Años de experiencia: " + experiencia);
    }

    public void cambiarMateria(String nuevaMateria) {
        this.materia = nuevaMateria;
    }

    public boolean esExperimentado() {
        return experiencia >= 8;
    }
}
