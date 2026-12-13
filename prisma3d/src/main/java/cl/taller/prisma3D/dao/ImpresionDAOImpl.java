package cl.taller.prisma3D.dao;

import cl.taller.prisma3D.conexion.ConexionBD;
import cl.taller.prisma3D.model.Cortelaser;
import cl.taller.prisma3D.model.Impresion;
import cl.taller.prisma3D.model.ImpresionFDM;
import cl.taller.prisma3D.model.ImpresionenResina;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImpresionDAOImpl implements ImpresionDAO {


    private static final int TIPO_FDM = 1;
    private static final int TIPO_RESINA = 2;
    private static final int TIPO_LASER = 3;

    private static final String SQL_OBTENER_TODOS = "SELECT id, encargo, rut, nombre, correo, descripcion, "
            + "cantidad, prioridad, material, gramos, mililitros, curado_adicional, "
            + "material_plancha, minutos_corte "
            + "FROM impresion ORDER BY id";

    private static final String SQL_INSERTAR = "INSERT INTO impresion (encargo, rut, nombre, correo, descripcion, "
            + "cantidad, prioridad, material, gramos, mililitros, curado_adicional, "
            + "material_plancha, minutos_corte) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR = "UPDATE impresion SET rut = ?, nombre = ?, correo = ?, "
            + "descripcion = ?, cantidad = ?, prioridad = ?, material = ?, gramos = ?, mililitros = ?, "
            + "curado_adicional = ?, material_plancha = ?, minutos_corte = ? "
            + "WHERE id = ?";

    private static final String SQL_ELIMINAR = "DELETE FROM impresion WHERE id = ?";

    @Override
    public List<Impresion> obtenerTodos() throws PersistenciaException {
        List<Impresion> impresiones = new ArrayList<>();
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_OBTENER_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                impresiones.add(crearDesdeFila(rs));
            }
            return impresiones;

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible obtener las impresiones. Verifique la conexión con la base de datos.", e);
        } catch (IllegalArgumentException e) {
            throw new PersistenciaException("Hay una impresión con datos inválidos en la base de datos.", e);
        }
    }

    @Override
    public void insertar(Impresion impresion) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {

            ps.setInt(1, idTipoDe(impresion));
            asignarDatos(ps, impresion, 2);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible insertar la impresión.", e);
        }
    }

    @Override
    public void actualizar(Impresion impresion) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {

            asignarDatos(ps, impresion, 1);
            ps.setInt(13, impresion.getId());

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException(
                        "No fue posible actualizar la impresión: ya no existe en la base de datos.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar la impresión " + impresion.getId() + ".", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar la impresión.", e);
        }
    }

    private int idTipoDe(Impresion impresion) {

        if (impresion instanceof ImpresionFDM) {
            return TIPO_FDM;
        } else if (impresion instanceof ImpresionenResina) {
            return TIPO_RESINA;
        }
        return TIPO_LASER;
    }

    private void asignarDatos(PreparedStatement ps, Impresion i, int inicio) throws SQLException {

        // Datos comunes
        ps.setString(inicio, i.getRut());
        ps.setString(inicio + 1, i.getNombre());
        ps.setString(inicio + 2, i.getCorreo());
        ps.setString(inicio + 3, i.getDescripcion());
        ps.setInt(inicio + 4, i.getCantidad());
        ps.setInt(inicio + 5, i.getPrioridad());

        // Datos propios de cada tipo
        if (i instanceof ImpresionFDM fdm) {
            ps.setInt(inicio + 6, fdm.getMaterial());
            ps.setInt(inicio + 7, fdm.getGramos());
            ps.setNull(inicio + 8, Types.INTEGER);
            ps.setNull(inicio + 9, Types.BOOLEAN);
            ps.setNull(inicio + 10, Types.INTEGER);
            ps.setNull(inicio + 11, Types.INTEGER);
        } else if (i instanceof ImpresionenResina resina) {
            ps.setNull(inicio + 6, Types.INTEGER);
            ps.setNull(inicio + 7, Types.INTEGER);
            ps.setInt(inicio + 8, resina.getMilimetros());
            ps.setBoolean(inicio + 9, resina.isCuradoaDicional());
            ps.setNull(inicio + 10, Types.INTEGER);
            ps.setNull(inicio + 11, Types.INTEGER);
        } else if (i instanceof Cortelaser laser) {
            ps.setNull(inicio + 6, Types.INTEGER);
            ps.setNull(inicio + 7, Types.INTEGER);
            ps.setNull(inicio + 8, Types.INTEGER);
            ps.setNull(inicio + 9, Types.BOOLEAN);
            ps.setInt(inicio + 10, laser.getMaterial_plancha());
            ps.setInt(inicio + 11, laser.getMinutos_corte());
        }
    }

    private Impresion crearDesdeFila(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        int idTipo = rs.getInt("encargo");
        String rut = rs.getString("rut");
        String nombre = rs.getString("nombre");
        String correo = rs.getString("correo");
        String descripcion = rs.getString("descripcion");
        int cantidad = rs.getInt("cantidad");
        int prioridad = rs.getInt("prioridad");

        Impresion impresion;

        if (idTipo == TIPO_FDM) {
            impresion = new ImpresionFDM(id, nombre, rut, correo, descripcion, cantidad, prioridad,
                    rs.getInt("material"),
                    rs.getInt("gramos")
            );
        } else if (idTipo == TIPO_RESINA) {
            impresion = new ImpresionenResina(id, nombre, rut, correo, descripcion, cantidad, prioridad,
                    rs.getInt("mililitros"),
                    rs.getBoolean("curado_adicional")
            );
        } else if (idTipo == TIPO_LASER) {
            impresion = new Cortelaser(id, nombre, rut, correo, descripcion, cantidad, prioridad,
                    rs.getInt("material_plancha"),
                    rs.getInt("minutos_corte")
            );
        } else {
            throw new SQLException("Tipo de impresión desconocido: " + idTipo);
        }

        return impresion;
    }
}