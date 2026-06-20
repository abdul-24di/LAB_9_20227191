package lab9.lab9_20227191.dto;

public class docenteDTO {

    //ATRIBUTOS
    private int idDocente;
    private String especialidad;
    private String nombre;

    public docenteDTO() {}
    //constructores

    public docenteDTO(int idDocente, String especialidad, String nombre) {
        this.idDocente = idDocente;
        this.especialidad = especialidad;
        this.nombre = nombre;
    }

    //get and set

    public int getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(int idDocente) {
        this.idDocente = idDocente;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
