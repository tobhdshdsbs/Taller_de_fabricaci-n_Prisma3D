package cl.taller.prisma3D.dao;

public class PersistenciaException extends Exception {
    private static final long serialVersionUID = 1L;
/// tomas
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }

    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
