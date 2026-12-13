package cl.taller.prisma3D.model;

public class ImpresionFDM extends Impresion {

    private String TIPO = "FDM";

    private int material;
    private int gramos;

    private double costoPla = 40, costoPETG = 55, costoABS = 60;
    private  double costoPrioridad = 1.25;


    public ImpresionFDM(int id,String nombre, String rut,String correo , String descripcion, int cantidad, int prioridad, int material, int gramos) {
        super(id, nombre,rut,correo, descripcion, cantidad, prioridad);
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

    @Override
    public double calcularCostoEncargo() {

        double costo = 0;
        if (material == 1) {
            costo +=  costoPla*gramos;
        } else if (material == 2 ) {
            costo +=  costoPETG*gramos;
        } else if (material == 3) {
            costo +=  costoABS*gramos;
        }

        if (getPrioridad() == 2 )
        {
            costo += costo*costoPrioridad;
        }

        return costo;

    }

    @Override
    public String getTipo() {
        return TIPO;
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


}

