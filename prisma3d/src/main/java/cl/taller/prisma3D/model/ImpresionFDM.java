package cl.taller.prisma3D.model;

public class ImpresionFDM extends Impresion implements ConsumeMaterial {

    private int material;
    private int gramos;

    private double costoPla = 40, costoPETG = 55, costoABS = 60;
    private  double costoPrioridad = 1.25;


    public ImpresionFDM(int id, int encargo, String descripcion, int cantidad, int prioridad, int material, int gramos) {
        super(id, encargo, descripcion, cantidad, prioridad);
        this.setMaterial(material);
        this.setGramos(gramos);

    }

    public void setMaterial(int material) {

        if (material >= 1 && material <= 3){
            this.material = material;
        }else {
            throw new IllegalArgumentException("NO EXISTE ESTE TIPO DE MATERIAL");
        }
    }

    public int getMaterial() {
        return material;
    }

    public int getGramos() {
        return gramos;
    }

    public void setGramos(int gramos) {

        if (gramos >= 1 && gramos <= 2000){
            this.gramos = gramos;
        }else {
            throw new IllegalArgumentException("CANTIDAD DE GRAMOS INVALIDA");
        }

    }

///a
    public double calcularCostoEncargo() {

        double costo = 0;
        if (material == 1) {
            costoPla +=  40*gramos;
        } else if (material == 2 ) {
            costoPETG +=  55*gramos;
        } else if (material == 3) {
            costoABS +=  60*gramos;
        }

        if (getPrioridad() == 2 )
        {
            costo += costo*costoPrioridad;
        }

        return costo;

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

