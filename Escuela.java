/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cp.integrador.escuela;
import java.util.ArrayList;

public class Escuela {
    
    private String nombre;
    private ArrayList<Curso> cursos;
    
    public Escuela(String pNombre){
        nombre = pNombre;
        cursos = new ArrayList<>();
    }
    
    public void gregarCurso(Curso curso){
        cursos.add(curso);
    }
    
    public void eliminarCurso(Curso curso){
        cursos.remove(curso);
    }
    
    public Curso buscarCurso(String nombre){
        for (Curso curso : cursos){
            if(curso.getNombre().equals(nombre)){
                return curso;
            }
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }
    
    
}
