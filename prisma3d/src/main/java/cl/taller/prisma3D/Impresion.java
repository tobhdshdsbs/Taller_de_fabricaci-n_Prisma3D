package cl.taller.prisma3D;

public abstract class Impresion {
    private int id;
    private int encargo;
    private String descripcion;
    private int cantidad;
    private int prioridad;

    public Impresion(int id, int encargo, String descripcion, int cantidad, int prioridad){
        this.id = id;
        this.encargo = encargo;
        this.descripcion = descripcion;
        this.cantidad =cantidad;
        this.prioridad =prioridad;
    }

    protected Impresion() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEncargo() {
        return encargo;
    }

    public void setEncargo(int encargo) {
        this.encargo = encargo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Encargo: " + encargo
                + " | Descripción: " + descripcion
                + " | Cantidad: " + cantidad
                + " | Prioridad: " + prioridad;
    }
}

