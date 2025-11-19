public class App {
public static void main(String[] args){
        // Demostración de polimorfismo con MiembroUniversidad
        universidad uni = new universidad("Universidad Ejemplo", "Calle Falsa 123", 20);

        // Crear un estudiante, un profesor y un miembro de personal
        estudiante est = new estudiante("Juan", "Pérez", 20, "11111111", "Ingeniería", 8.5);
        Profesor prof = new Profesor("Carlos", "García", 45, "22222222", "Matemática", 15, "Álgebra");
        personal pers = new personal("Ana", "López", 30, "33333333", "Administración", "Administrativo", "2020-03-01");

        // Agregar el estudiante también a la lista específica de estudiantes
        uni.agregarEstudiante(est);

        // Agregar todos los miembros a la universidad usando la interfaz MiembroUniversidad
        uni.agregarMiembro(est);
        uni.agregarMiembro(prof);
        uni.agregarMiembro(pers);

        System.out.println();
        System.out.println("=== LISTA DE MIEMBROS (polimorfismo) ===");
        // Este método procesa todos los miembros llamando a su implementación de
        // obtenerInformacionRelevante() sin conocer la clase concreta — es polimorfismo.
        uni.listarMiembros();

        System.out.println();
        System.out.println("=== COMPORTAMIENTOS ESPECÍFICOS POR CLASE ===");
        // Llamadas a métodos concretos de cada instancia (mismo mensaje, distinta salida según la clase)
        System.out.println("Estudiante -> ObtenerRol: " + est.ObtenerRol());
        System.out.println("Profesor  -> ObtenerRol: " + prof.ObtenerRol());
        System.out.println("Personal  -> ObtenerRol: " + pers.ObtenerRol());

        System.out.println();
        System.out.println("est.toString():\n" + est.toString());
        System.out.println("prof.toString():\n" + prof.toString());
        System.out.println("pers.toString():\n" + pers.toString());
    }

}


//Iterativo: preferible en Java para la mayoría de operaciones sobre arreglos: más eficiente en memoria, sin riesgo de StackOverflow, más rápido por menor overhead.
//Recursivo: bueno para expresar ideas elegantes y para problemas que se dividen naturalmente; útil para la enseñanza. Evitarlo para recorridos lineales de arreglos grandes en Java.
