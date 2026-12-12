package cl.taller.prisma3D.model;

public abstract class Impresion {

    private int id;
    private String descripcion;
    private int cantidad;
    private int prioridad;
///"s
    public Impresion(int id, int encargo, String descripcion, int cantidad, int prioridad){
        this.id = id;
        this.descripcion = descripcion;
        this.cantidad =cantidad;
        this.prioridad =prioridad;
    }

    protected Impresion() {
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        if(id<0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }else {

            this.id = id;
        }

    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {

        if (descripcion != null && !descripcion.isBlank()) {
            this.descripcion = descripcion.trim();
        } else {
            throw new IllegalArgumentException("la descripcion no puede estar vacío.");
        }

    }

    public int getCantidad() {
        return  this.cantidad;
    }

    public void setCantidad(int cantidad) {

        if (cantidad >= 1 && cantidad <= 2000) {
            this.cantidad = cantidad;
        } else {
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y 2000.");
        }

    }

    public int getPrioridad() {
        return this.prioridad;
    }

    public void setPrioridad(int prioridad) {
        if (prioridad >= 1 && prioridad <= 2) {
            this.prioridad = prioridad;
        } else {
            throw new IllegalArgumentException("La prioridad debe estar entre 1 y 2.");
        }
    }


    public abstract double calcularCostoEncargo();
    public abstract String getTipo();
}

