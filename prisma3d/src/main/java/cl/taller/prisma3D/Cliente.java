package cl.taller.prisma3D;

public class Cliente {
    private String rut;
    private String nombrecompleto;
    private String correo;

    public Cliente(String rut, String nombrecompleto, String correo){
        this.rut = rut;
        this.nombrecompleto = nombrecompleto;
        this.correo = correo;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombrecompleto) {
        this.nombrecompleto = nombrecompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}


