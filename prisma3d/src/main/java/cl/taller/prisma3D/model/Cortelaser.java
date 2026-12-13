package cl.taller.prisma3D.model;

public class Cortelaser extends Impresion {


    private String TIPO = "Laser";

    private int material_plancha;
    private int minutos_corte;
    private  double costoPrioridad = 1.25;
    private double valorBase = 500;
    private double valorAdicionalAcrilico = 200;

    public Cortelaser(int id,String nombre, String rut,String correo, String descripcion, int cantidad, int prioridad, int material_plancha, int minutos_corte){
        super(id, nombre,rut,correo, descripcion, cantidad, prioridad);
        setMaterial_plancha(material_plancha);
        setMinutos_corte(minutos_corte);


    }

    ///2

    public int getMaterial_plancha() {
        return material_plancha;
    }

    public void setMaterial_plancha(int material_plancha) {

        if (material_plancha >= 1 && material_plancha <= 3){
            this.material_plancha = material_plancha;
        }else {
            throw new IllegalArgumentException("NO EXISTE ESTE TIPO DE MATERIAL");
        }



    }

    public int getMinutos_corte() {
        return minutos_corte;
    }

    public void setMinutos_corte(int minutos_corte) {
        if (minutos_corte >= 1 && minutos_corte <= 240) {
        this.minutos_corte = minutos_corte;}
        else {
            throw new IllegalArgumentException(
                    "Los minutos de corte deben estar entre 1 y 240."
            );
        }
    }


    @Override
    public double calcularCostoEncargo(){

        double costo=valorBase*minutos_corte;

        if (material_plancha == 2 ){
            costo+= valorAdicionalAcrilico;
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
        int precio = minutos_corte * 500;

        if (material_plancha == 2) {
            precio = precio + 2000;
        }

        precio = precio * getCantidad();

        return super.toString()
                + " | Material de plancha: " + material_plancha
                + " | Minutos de corte: " + minutos_corte
                + " | Precio total: $" + precio;
    }
}