import java.util.Objects;

public class Materia {
    private String nombre;
    private double creditos;
    private String codigo;
    private double calificacion;
    private Profesor profesor;
    
    public Materia(String nombre, double creditos, String codigo, double calificacion, Profesor profesor) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.codigo = codigo;
        this.calificacion = calificacion;
        this.profesor = profesor;
    }
    // Getters y setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }   
    public double getCreditos() {
        return creditos;
    }
    public void setCreditos(double creditos) {
        this.creditos = creditos;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public double getCalificacion() {
        return calificacion;
    }
    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }
    public Profesor getProfesor() {
        return profesor;
    }
    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

     @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Materia materia = (Materia) o;
        return Objects.equals(codigo, materia.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }


    @Override
    public String toString() {
    
        return "Materia: " + nombre
                + "\n Codigo: " + codigo
                + "\n  Creditos: " + creditos
                + "\n  Calificacion: " + calificacion
                + "\n Profesor: " + profesor;
    }
}

