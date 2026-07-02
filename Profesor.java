
package cp.integrador.escuela;


public class Profesor {
    private String nombre;
    private String especialidad;
    
    public Profesor(String pNombre, String pEspecialidad){
        this.nombre = pNombre;
        this.especialidad = pEspecialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    
}
