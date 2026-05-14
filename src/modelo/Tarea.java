package modelo;

public class Tarea {

    private int id;
    private String titulo;
    private String descripcion;
    private String fecha;
    private String prioridad;
    private String estado;

    // Constructor vacío
    public Tarea() {

    }
// Constructor sin ID (para insertar tareas nuevas)
public Tarea(String titulo, String descripcion, String fecha, String prioridad, String estado) {
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.fecha = fecha;
    this.prioridad = prioridad;
    this.estado = estado;
}

    // Constructor con parámetros
    public Tarea(int id, String titulo, String descripcion, String fecha, String prioridad, String estado) {

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}