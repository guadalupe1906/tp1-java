public class Profesor extends persona implements MiembroUniversidad {
    String especialidad;
    int anosExperiencia;
    String materiasAsignadas[];
    
    // Constructor que delega los atributos comunes a la superclase
    public Profesor(String n, String a, int e, String d, String especialidad, int anosExperiencia, String materiasAsignadas) {
        super(n, a, e, d);
        this.especialidad = especialidad;
        this.anosExperiencia = anosExperiencia;
        this.materiasAsignadas[10]= materiasAsignadas;
    }

   
    // Getters y setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    public String[] getMateriasAsignadas() {
        return materiasAsignadas;
    }

    public void setMateriasAsignadas(String[] materiasAsignadas) {
        this.materiasAsignadas = materiasAsignadas;
    }

    void asignarMateria(Materia materia) {
        
        
    }
    @Override
    public String toString() {
        return super.toString()
        +"\n Especialidad:" + especialidad
        +"\n Anos de Experiencia:" + anosExperiencia
        +"\n Materias Asignadas:"+ materiasAsignadas;

    }
    @Override
    public String ObtenerRol() {
        return "Profesor - ";
    }

    @Override   
    public String obtenerInformacionRelevante() {
        return ObtenerRol() + "Especialidad: " + especialidad + ", Años de Experiencia: " + anosExperiencia;
    }
}

    





    
