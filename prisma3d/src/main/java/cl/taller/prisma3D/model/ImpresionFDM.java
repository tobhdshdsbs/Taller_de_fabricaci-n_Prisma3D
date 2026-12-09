package cl.taller.prisma3D.model;

public class ImpresionFDM extends Impresion implements ConsumeMaterial {
    private int id;
    private int encargo;
    private String descripcion;
    private int cantidad;
    private int prioridad;
    private int material;
    private int gramos;

    public ImpresionFDM(int id, int encargo, String descripcion, int cantidad, int prioridad, int material, int gramos) {
        super(id, encargo, descripcion, cantidad, prioridad);
        setMaterial(material);
        setGramos(gramos);

    }

    public void setMaterial(int material) {
        this.material = material;
    }

    public int getMaterial() {
        return material;
    }

    public int getGramos() {
        return gramos;
    }

    public void setGramos(int gramos) {
        this.gramos = gramos;
    }
    @Override
    public String getDescripcion() {
        String nombreMaterial = "";
        if (material == 1) {
            nombreMaterial = "PLA";
        } else if (material == 2) {
            nombreMaterial = "PETG";
        } else if (material == 3) {
            nombreMaterial = "ABS";
        }
        return super.getDescripcion() + " - Material: " + nombreMaterial;
    }


    @Override
    public String toString() {
        int precio = 0;

        if (material == 1) {
            precio = gramos * 40;
        } else if (material == 2) {
            precio = gramos * 55;
        } else if (material == 3) {
            precio = gramos * 60;
        }
        return "ImpresionFDM{" +
                "id=" + getId() +
                ", descripcion='" + getDescripcion() + '\'' +
                ", gramos=" + gramos + "g" +
                ", precio total=$" + (precio * getCantidad()) +
                '}';
    }

    @Override
    public int materialTotal() {
        return gramos * getCantidad();
    }
}

