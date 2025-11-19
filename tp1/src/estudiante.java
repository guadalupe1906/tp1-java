import java.util.Objects;

public class estudiante extends persona implements MiembroUniversidad {

  private String carrera;
  private double promedio; 
  private Materia[]Materias;
  private int cantidad;
  
 
 estudiante(String n, String a, int e, String d, String carrera, double promedio) {
        super(n, a, e, d);
        this.carrera = carrera ;
        this.promedio = promedio ;
        this.Materias = new Materia[10];
    }

//metdos getter (ver el valor del atributo) y setter (cambiar el valor)


    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getPromedio() {
        return promedio;
    }
    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        } else {
            System.out.println(" Error: el promedio debe estar entre 0 y 10.");}}

    public void agregarMateria(Materia nuevaMateria) {
        if (this.Materias == null) {
            this.Materias = new Materia[10];
        }
        if (cantidad < Materias.length) {
            Materias[cantidad] = nuevaMateria;
            cantidad++;
        } else {
            System.out.println("No se pueden agregar más materias.");
        }
    }

    /**
     * Calcula el promedio de las materias almacenadas en esta instancia de forma iterativa.
     * @return promedio (0.0 si no hay materias)
     */
    public double calcularPromedioIterativo() {
        if (Materias == null || cantidad == 0) return 0.0;
        double suma = 0.0;
        int cont = 0;
        for (int i = 0; i < cantidad; i++) {
            if (Materias[i] != null) {
                suma += Materias[i].getCalificacion();
                cont++;
            }
        }
        return cont == 0 ? 0.0 : suma / cont;
    }

    /**
     * Calcula el promedio de forma recursiva sobre las primeras `indice` posiciones del arreglo.
     * Si el arreglo es nulo o indice <= 0 devuelve 0.0.
     * @param materias arreglo de Materia (puede contener nulls)
     * @param indice número de elementos a considerar (por ejemplo la cantidad de materias)
     * @return promedio de calificaciones
     */
    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (materias == null || indice <= 0) return 0.0;
        double suma = sumarRecursivo(materias, indice);
        int cont = 0;
        for (int i = 0; i < indice; i++) {
            if (materias[i] != null) cont++;
        }
        return cont == 0 ? 0.0 : suma / cont;
    }

    // Helper recursivo que suma calificaciones desde 0 hasta indice-1
    private static double sumarRecursivo(Materia[] materias, int indice) {
        if (indice <= 0) return 0.0;
        double anterior = sumarRecursivo(materias, indice - 1);
        Materia m = materias[indice - 1];
        double val = (m != null) ? m.getCalificacion() : 0.0;
        return anterior + val;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        persona persona1 = (persona) o;
        return Objects.equals(documento, persona1.documento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(documento);
    }

    @Override
public String toString() {
    return super.toString() +
           "\nCarrera: " + carrera +
           "\nPromedio: " + promedio;
}

    @Override
    public String ObtenerRol() {
        return "Estudiante";
    }
    @Override
    public String obtenerInformacionRelevante() {
        return ObtenerRol() + "Carrera: " + carrera + ", Promedio: " + promedio;
}
}
    

        

      
      
  
      