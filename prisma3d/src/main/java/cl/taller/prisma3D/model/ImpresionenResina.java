package cl.taller.prisma3D.model;

public class ImpresionenResina extends Impresion implements ConCurado {

    private String TIPO = "Resina";

    private int milimetros;

    private boolean curadoaDicional;

    private double costoPorMM = 120;
    private double CostoCurado = 1500;
    private  double costoPrioridad = 1.25;

    public ImpresionenResina(int id,String nombre, String rut,String correo, String descripcion, int cantidad, int prioridad, int milimetros, boolean curadoadicional){
        super(id, nombre,rut,correo, descripcion, cantidad, prioridad);
        this.setMilimetros(milimetros);
        this.setCuradoaDicional(curadoadicional);
    }
//s
    public int getMilimetros() {
        return milimetros;
    }

    public void setMilimetros(int milimetros){
        if (milimetros >= 1 && milimetros <= 1000) {
            this.milimetros = milimetros;
        }else {
            throw new IllegalArgumentException(
                    "Los milímetros deben estar entre 1 y 1000."
            );
        }
    }
    @Override
    public boolean isCuradoaDicional() {
        return curadoaDicional;
    }

    @Override
    public void setCuradoaDicional(boolean curadoaDicional) {
        this.curadoaDicional = curadoaDicional;
    }

    @Override
    public double calcularCostoEncargo(){

        double costo = costoPorMM*milimetros;
        if (this.curadoaDicional){
            costo += CostoCurado;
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
        String curadoTexto = curadoaDicional ? "Sí" : "No";
        int precio = milimetros * 120;

        if (curadoaDicional) {
            precio = precio + 1500;
        }
        return super.toString()
                + " | Milímetros: " + milimetros
                + " | Curado adicional: " + curadoTexto
                + " | Precio total: $" + (precio * getCantidad());
    }



}
