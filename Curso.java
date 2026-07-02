
package cp.integrador.escuela;

import java.util.ArrayList;

public class Curso {
    private String nombre;
    Profesor profesor;
    Estudiante estudiante;
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();
    
    public Curso(String pNombre){
        this.nombre = pNombre;
    }
    
    public void asignarProfesor(Profesor profesor){
        this.profesor = profesor;
    }
    
    public void asignarEstdudiante(Estudiante estudiante){
        this.estudiantes.add(estudiante);
    }
    
    public void eliminarEstudiante(Estudiante estudiante){
        this.estudiantes.remove(estudiante);
    }

    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }
    
    public double calcularPromedioGeneral(){
        double promedio = 0;
        for (Estudiante estudiante : estudiantes){
            promedio += estudiante.boletin.getNotaFinal();
        }
        return promedio / estudiantes.size();
    }
    
}
