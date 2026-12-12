package cl.taller.prisma3D.dao;

import cl.taller.prisma3D.model.Impresion;

import java.util.List;

public interface ImpresionDAO {


    List<Impresion> obtenerTodos() throws PersistenciaException;

    void insertar(Impresion habitacion) throws PersistenciaException;

    void actualizar(Impresion habitacion) throws PersistenciaException;


    void eliminar(int id) throws PersistenciaException;


}
