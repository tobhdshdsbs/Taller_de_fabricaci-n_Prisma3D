package cl.taller.prisma3D.model;

import java.util.ArrayList;

public class Cliente {
    private String rut;
    private String nombrecompleto;
    private String correo;
    private ArrayList<Impresion> encargos;

    public Cliente(String rut, String nombrecompleto, String correo) {
        this.rut = rut;
        this.nombrecompleto = nombrecompleto;
        this.correo = correo;
        this.encargos = new ArrayList<>();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank())
        {
            throw new IllegalArgumentException("El rut no puede estar vacío.");
        }

        this.rut = rut;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public void setNombrecompleto(String nombreCompleto) {

        if (nombreCompleto == null || nombreCompleto.isBlank())
        {
            throw new IllegalArgumentException("El nombreCompleto no puede estar vacío.");
        }
        this.nombrecompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank())
        {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }

        this.correo = correo;
    }


    public void agregarEncargo(Impresion encargo) {
        if (encargos.size() < 5) {
            encargos.add(encargo);
        } else {
            System.out.println("El cliente ya tiene 5 encargos.");
        }
    }

    public ArrayList<Impresion> getEncargos() {
        return encargos;
    }
}



