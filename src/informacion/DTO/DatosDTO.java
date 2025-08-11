package informacion.DTO;

public class DatosDTO {
    
    String nombre;
    String edad;
    String correo;
    String numcell;

    public DatosDTO() {
    }

    public DatosDTO(String nombre, String edad, String correo, String numcell) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.numcell = numcell;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNumcell() {
        return numcell;
    }

    public void setNumcell(String numcell) {
        this.numcell = numcell;
    }
}
