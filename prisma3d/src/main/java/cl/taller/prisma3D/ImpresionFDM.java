package cl.taller.prisma3D;

import javafx.scene.paint.Material;

import static java.lang.reflect.Array.set;

public class ImpresionFDM extends Impresion {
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
        return "ImpresionFDM{" +
                "id=" + getId() +
                ", descripcion='" + getDescripcion() + '\'' +
                ", gramos=" + gramos + "g" +
                '}';
    }

    @Override
    public double calcularCosto() {
        return 0;
    }

    @Override
    public int calcularTiempo() {
        return 0;
    }
}

