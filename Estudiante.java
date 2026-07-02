
package cp.integrador.escuela;


public class Estudiante {
    private String nombre;
    private int edad;
    Boletin boletin;
    
    public Estudiante(String pNombre, int pEdad, double pNota1, double pNota2){
        boletin.actualizarNotas(pNota1, pNota2);
        this.nombre = pNombre;
        this.edad = pEdad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Boletin getBoletin() {
        return boletin;
    }
    
    public double getNotaFinal(){
        return boletin.getNotaFinal();
    }
    
    public boolean estaAprobado(double notaMinima){
       return getNotaFinal() > notaMinima;
    }
}
