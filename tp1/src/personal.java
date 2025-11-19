public class personal extends persona implements MiembroUniversidad {
    
    private String departamento;
    private String puesto;
    private String fechadeIngreso;


    public personal(String n, String a, int e, String d, String departamento, String puesto, String fechadeIngreso) {
    super(n, a, e, d);
    this.departamento = departamento;
    this.puesto = puesto;
    this.fechadeIngreso = fechadeIngreso;
    };
   

    //getters y setters
    public String getDepartamento() {
        return departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    public String getPuesto() {
        return puesto;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public String getFechadeIngreso() {
        return fechadeIngreso;
    }
    public void setFechadeIngreso(String fechadeIngreso) {
        this.fechadeIngreso = fechadeIngreso;
    }
@Override
public String toString() {
   
    return super.toString()
    +"\n Departamento:" +departamento
    +"\n Puesto:" + puesto
    +"\n Fecha de ingreso:" + fechadeIngreso;

}
@Override
public String ObtenerRol() {
    return "Personal Administrativo - ";
}
    
@Override
    public String obtenerInformacionRelevante() {
        return ObtenerRol() + "Departamento: " + departamento + ", Puesto: " + puesto + ", Fecha de Ingreso: " + fechadeIngreso;
    }

    
}
