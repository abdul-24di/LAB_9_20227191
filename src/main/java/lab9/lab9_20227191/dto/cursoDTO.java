package lab9.lab9_20227191.dto;

public class cursoDTO {

    //ATRIBUTOS
    private int idCurso;
    private String codigo;
    private String nombre;
    private int creditos;
    private docenteDTO docente;

    public cursoDTO() {}
    //constructor

    public cursoDTO(int idCurso, String codigo, String nombre, int creditos, docenteDTO docente) {
        this.idCurso = idCurso;
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.docente = docente;
    }

    //get and set


    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public docenteDTO getDocente() {
        return docente;
    }

    public void setDocente(docenteDTO docente) {
        this.docente = docente;
    }
}
