public class persona {
    String nombre;
    String apellido;
    int edad;
    String documento;

  public persona(String n, String a, int e, String d) {
        nombre = n;
        edad = e;
        apellido = a;
        documento = d;
    }



     public void Persona(String nombre, String apellido, int edad, String documento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.documento = documento;
    }

    // Constructor sin parámetros (opcional)
    public void Persona() {
        this.nombre = "Nombre";
        this.apellido = "Apellido";
        this.edad = 0;
        this.documento = "Documento";
    }

    //get
    public String getApellido() {
        return apellido;
    }
    public String getDocumento() {
        return documento;
    }
    public int getEdad() {
        return edad;
    }
    public String getNombre() {
        return nombre;
    }

    //set
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setDocumento(String documento) {
        this.documento = documento;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
    @Override
    public String toString() {
        return "nombre:" + nombre 
        + "\nedad:" + edad 
        + "\napellido:" + apellido 
        + "\ndocumento:" + documento
        ;}


   

    
}
