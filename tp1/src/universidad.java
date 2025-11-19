import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class universidad {

    private String nombre;
    private String direccion;
    private estudiante[] Estudiantes;
    private int cantidad;
    private List<MiembroUniversidad> miembros;

    public universidad(String nombre, String direccion, int capacidadMax) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.Estudiantes = new estudiante[capacidadMax];
        this.cantidad = 0;
        this.miembros = new ArrayList<>();
    }

    public void agregarEstudiante(estudiante nuevoEstudiante) {
        if (cantidad < Estudiantes.length) {  // usar capacidad real
            Estudiantes[cantidad] = nuevoEstudiante;
            cantidad++;
        } else {
            System.out.println("No puedo agregar más estudiantes.");
        }
    }

    public void listarEstudiantes() {
        if (cantidad == 0) { // si no hay estudiantes
            System.out.println("No hay estudiantes en la universidad " + nombre);
            return;
        }

        System.out.println("Estudiantes de la universidad " + nombre + ":");
        for (int i = 0; i < cantidad; i++) { // recorrer desde cero
            System.out.println(
                Estudiantes[i].getNombre() + " " + Estudiantes[i].getApellido()
            );
        }
    }

    public estudiante buscarEstudiante(String nombre) {
        for (int i = 0; i < cantidad; i++) {
            if (Estudiantes[i].getNombre().equalsIgnoreCase(nombre)) {
                return Estudiantes[i];
            }
        }
        return null;
    }

      @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        universidad that = (universidad) o;
        return Objects.equals(nombre, that.nombre) &&
               Objects.equals(direccion, that.direccion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, direccion);
    }

    public void agregarMiembro(MiembroUniversidad miembro) {
        miembros.add(miembro);
        System.out.println(miembro.ObtenerRol() + " agregado correctamente.");
    }

    public void listarMiembros() {
        System.out.println("Miembros de la universidad " + nombre + ":");
        for (MiembroUniversidad miembro : miembros) {
            System.out.println(miembro.obtenerInformacionRelevante());
        }
    }
    public void ListarPorRol(String rol) {
        System.out.println("Miembros con rol " + rol + ":");
        for (MiembroUniversidad miembro : miembros) {
            if (miembro.ObtenerRol().equalsIgnoreCase(rol)) {
                System.out.println(miembro.obtenerInformacionRelevante());
            }
        }
    }

    /**
     * Versión iterativa: cuenta cuántos estudiantes de esta universidad pertenecen a la carrera indicada.
     */
    public int contarEstudiantesIterativo(String carrera) {
        if (carrera == null || Estudiantes == null || cantidad == 0) return 0;
        int contador = 0;
        for (int i = 0; i < cantidad; i++) {
            estudiante e = Estudiantes[i];
            if (e != null && e.getCarrera() != null && e.getCarrera().equalsIgnoreCase(carrera)) {
                contador++;
            }
        }
        return contador;
    }

    /**
     * Helper estático recursivo que cuenta estudiantes en el arreglo `estudiantes`
     * comparando la carrera (case-insensitive) hasta la posición `indice` (no inclusive).
     * Nota: la clase de proyecto usa `estudiante` en minúscula.
     */
    public static int contarEstudiantesRecursivo(estudiante[] estudiantes, String carrera, int indice) {
        if (carrera == null || estudiantes == null || indice <= 0) return 0;
        // procesar el elemento de índice (indice-1)
        int cuentaAnterior = contarEstudiantesRecursivo(estudiantes, carrera, indice - 1);
        estudiante e = estudiantes[indice - 1];
        if (e != null && e.getCarrera() != null && e.getCarrera().equalsIgnoreCase(carrera)) {
            return cuentaAnterior + 1;
        }
        return cuentaAnterior;
    }

    /**
     * Wrapper de instancia para invocar la versión recursiva usando los estudiantes almacenados.
     */
    public int contarEstudiantesRecursivo(String carrera) {
        return contarEstudiantesRecursivo(this.Estudiantes, carrera, this.cantidad);
    }

    /**
     * Versión iterativa para buscar un estudiante por documento.
     */
    public estudiante buscarEstudianteIterativo(String documento) {
        if (documento == null || Estudiantes == null) return null;
        for (int i = 0; i < cantidad; i++) {
            estudiante e = Estudiantes[i];
            if (e != null && e.getDocumento() != null && e.getDocumento().equalsIgnoreCase(documento)) {
                return e;
            }
        }
        return null;
    }

    /**
     * Versión recursiva estática que busca en el arreglo `estudiantes` hasta `indice` (no inclusive).
     * Devuelve la instancia encontrada o null si no existe.
     */
    public static estudiante buscarEstudianteRecursivo(estudiante[] estudiantes, String documento, int indice) {
        if (documento == null || estudiantes == null || indice <= 0) return null;
        // buscar en la porción anterior
        estudiante encontrado = buscarEstudianteRecursivo(estudiantes, documento, indice - 1);
        if (encontrado != null) return encontrado;
        // revisar el elemento actual (indice - 1)
        estudiante actual = estudiantes[indice - 1];
        if (actual != null && actual.getDocumento() != null && actual.getDocumento().equalsIgnoreCase(documento)) {
            return actual;
        }
        return null;
    }

    /**
     * Wrapper de instancia para la búsqueda recursiva usando los estudiantes almacenados.
     */
    public estudiante buscarEstudianteRecursivo(String documento) {
        return buscarEstudianteRecursivo(this.Estudiantes, documento, this.cantidad);
    }

    /**
     * Ordena por apellido usando Selection Sort la porción [0, n) del arreglo proporcionado.
     * Devuelve el mismo arreglo pasado como parámetro (se modifica in-place).
     * Esta implementación es segura frente a elementos null: los trata como "mayores" y
     * los deja al final.
     */
    public static estudiante[] ordenarEstudiantesPorApellido(estudiante[] estudiantes, int n) {
        if (estudiantes == null || n <= 1) return estudiantes;

        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            // buscar el apellido "menor" (alfabéticamente) en [i+1, n)
            for (int j = i + 1; j < n; j++) {
                estudiante ej = estudiantes[j];
                estudiante emin = estudiantes[indiceMinimo];

                // Si ej es null, lo consideramos mayor — no cambia indiceMinimo
                if (ej == null) continue;

                // Si emin es null, entonces ej es menor -> actualizar
                if (emin == null) {
                    indiceMinimo = j;
                    continue;
                }

                String apellidoJ = ej.getApellido();
                String apellidoMin = emin.getApellido();

                // Seguridad contra nulls en apellidos
                if (apellidoJ == null && apellidoMin == null) continue;
                if (apellidoJ == null) continue; // null es mayor
                if (apellidoMin == null) {
                    indiceMinimo = j;
                    continue;
                }

                if (apellidoJ.compareToIgnoreCase(apellidoMin) < 0) {
                    indiceMinimo = j;
                }
            }

            // intercambiar si encontramos un mínimo distinto
            if (indiceMinimo != i) {
                estudiante temp = estudiantes[i];
                estudiantes[i] = estudiantes[indiceMinimo];
                estudiantes[indiceMinimo] = temp;
            }
        }

        return estudiantes;
    }

    /**
     * Wrapper de instancia: ordena los primeros `cantidad` estudiantes almacenados en la universidad
     * por apellido y devuelve el arreglo (modificado).
     */
    public estudiante[] ordenarEstudiantesPorApellido() {
        return ordenarEstudiantesPorApellido(this.Estudiantes, this.cantidad);
    }

    /**
     * Ordena la porción no nula del arreglo y realiza búsqueda binaria por apellido.
     * Retorna el índice dentro del arreglo `estudiantes` donde se encontró el apellido,
     * o -1 si no existe.
     * Nota: este método modifica in-place el arreglo (ordena los primeros elementos no nulos).
     */
    public static int busquedaBinariaEstudiantes(estudiante[] estudiantes, String apellido) {
        if (estudiantes == null || apellido == null) return -1;

        // contar elementos no nulos (n será la porción que ordenaremos y sobre la que buscaremos)
        int n = 0;
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) n++;
        }
        if (n == 0) return -1;

        // ordenar los primeros n elementos por apellido
        ordenarEstudiantesPorApellido(estudiantes, n);

        // búsqueda binaria clásica sobre [0, n-1]
        int left = 0;
        int right = n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            estudiante m = estudiantes[mid];
            if (m == null) {
                // por seguridad: si hay nulls dentro de la porción, ajustamos right
                right = mid - 1;
                continue;
            }
            String apMid = m.getApellido();
            if (apMid == null) {
                // considerar null como "mayor" y desplazar derecha
                left = mid + 1;
                continue;
            }

            int cmp = apMid.compareToIgnoreCase(apellido);
            if (cmp == 0) return mid;
            if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    /**
     * Wrapper de instancia que busca por apellido en los estudiantes de la universidad.
     */
    public int busquedaBinariaEstudiantes(String apellido) {
        return busquedaBinariaEstudiantes(this.Estudiantes, apellido);
    }
    
}


