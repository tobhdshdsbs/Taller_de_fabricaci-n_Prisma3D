package cl.taller.prisma3D.model;

public class Impresionenresina extends Impresion implements ConsumeMaterial {
    private int id;
    private int encargo;
    private String descripcion;
    private int cantidad;
    private int prioridad;
    private int milimetros;
    private boolean curadoadicional;

    public Impresionenresina(int id, int encargo, String descripcion, int cantidad, int prioridad, int milimetros, boolean curadoadicional){
        super(id, encargo, descripcion, cantidad, prioridad);
        setMilimetros(milimetros);
        setCuradoadicional(curadoadicional);
    }

    public int getMilimetros() {
        return milimetros;
    }

    public void setMilimetros(int milimetros){
        if (milimetros < 1 || milimetros > 1000) {
            throw new IllegalArgumentException(
                    "Los milímetros deben estar entre 1 y 1000."
            );
        }
        this.milimetros = milimetros;
    }

    public boolean isCuradoadicional() {
        return curadoadicional;
    }

    public void setCuradoadicional(boolean curadoadicional) {
        this.curadoadicional = curadoadicional;
    }

    @Override
    public String toString() {
        String curadoTexto = curadoadicional ? "Sí" : "No";
        int precio = milimetros * 120;

        if (curadoadicional) {
            precio = precio + 1500;
        }
        return super.toString()
                + " | Milímetros: " + milimetros
                + " | Curado adicional: " + curadoTexto
                + " | Precio total: $" + (precio * getCantidad());
    }

    @Override
    public int materialTotal() {
        return milimetros * getCantidad();
    }


}
