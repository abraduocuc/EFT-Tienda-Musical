package cl.duoc.tiendamusical.dao;

import cl.duoc.tiendamusical.config.ConexionBD;
import cl.duoc.tiendamusical.model.ProductoMusical;
import cl.duoc.tiendamusical.model.Vinilo;
import cl.duoc.tiendamusical.model.CD;
import cl.duoc.tiendamusical.model.Proveedor;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class ProductoDAOImpl implements ProductoDAO
{
    @Override
    public void guardar(ProductoMusical producto)
    {
        String sql = "INSERT INTO producto_musical VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar())
        {
            con.setAutoCommit(false);

            try
            {
                try (PreparedStatement ps = con.prepareStatement(sql))
                {
                    ps.setString(1, producto.getCodigo());
                    ps.setString(2, producto.getNombreAlbum());
                    ps.setString(3, producto.getArtista());
                    ps.setString(4, producto.getGeneroMusical());
                    ps.setInt(5, producto.getAnioLanzamiento());
                    ps.setDouble(6, producto.getPrecioBase());
                    ps.setString(7, producto.getEstado());
                    ps.setString(8, producto.getProveedor().getCodigo());

                    ps.executeUpdate();
                }

                if (producto instanceof Vinilo)
                {
                    Vinilo vinilo = (Vinilo) producto;

                    String consulta = "INSERT INTO vinilo VALUES (?, ?, ?)";

                    try (PreparedStatement ps = con.prepareStatement(consulta))
                    {
                        ps.setString(1, vinilo.getCodigo());
                        ps.setInt(2, vinilo.getTamanio());
                        ps.setInt(3, vinilo.getVelocidad());

                        ps.executeUpdate();
                    }
                }
                else if (producto instanceof CD)
                {
                    CD cd = (CD) producto;

                    String consulta = "INSERT INTO cd VALUES (?, ?, ?)";

                    try (PreparedStatement ps = con.prepareStatement(consulta))
                    {
                        ps.setString(1, cd.getCodigo());
                        ps.setInt(2, cd.getCantidadCanciones());
                        ps.setBoolean(3, cd.isEdicionDeluxe());

                        ps.executeUpdate();
                    }
                }
                else
                {
                    throw new IllegalArgumentException("Tipo de producto no válido");
                }

                con.commit();
            }
            catch (SQLException | RuntimeException e)
            {
                con.rollback();
                throw e;
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductoMusical> listar()
    {
        List<ProductoMusical> productos = new ArrayList<>();

        String sql = """
                SELECT p.*, pr.nombre, pr.telefono, pr.correo,
                       v.tamanio, v.velocidad,
                       c.cantidad_canciones, c.edicion_deluxe
                FROM producto_musical p
                INNER JOIN proveedor pr
                    ON p.codigo_proveedor = pr.codigo
                LEFT JOIN vinilo v ON p.codigo = v.codigo
                LEFT JOIN cd c ON p.codigo = c.codigo
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                Proveedor proveedor = new Proveedor(
                        rs.getString("codigo_proveedor"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                if (rs.getObject("tamanio") != null)
                {
                    Vinilo vinilo = new Vinilo(
                            rs.getString("codigo"),
                            rs.getString("nombre_album"),
                            rs.getString("artista"),
                            rs.getString("genero_musical"),
                            rs.getInt("anio_lanzamiento"),
                            rs.getDouble("precio_base"),
                            rs.getString("estado"),
                            proveedor,
                            rs.getInt("tamanio"),
                            rs.getInt("velocidad")
                    );

                    productos.add(vinilo);
                }
                else if (rs.getObject("cantidad_canciones") != null)
                {
                    CD cd = new CD(
                            rs.getString("codigo"),
                            rs.getString("nombre_album"),
                            rs.getString("artista"),
                            rs.getString("genero_musical"),
                            rs.getInt("anio_lanzamiento"),
                            rs.getDouble("precio_base"),
                            rs.getString("estado"),
                            proveedor,
                            rs.getInt("cantidad_canciones"),
                            rs.getBoolean("edicion_deluxe")
                    );

                    productos.add(cd);
                }
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }

        return productos;
    }

    @Override
    public void eliminar(String codigo)
    {
        try (Connection con = ConexionBD.conectar())
        {
            con.setAutoCommit(false);

            try
            {
                String[] consultas = {
                        "DELETE FROM vinilo WHERE codigo = ?",
                        "DELETE FROM cd WHERE codigo = ?",
                        "DELETE FROM producto_musical WHERE codigo = ?"
                };

                for (String sql : consultas)
                {
                    try (PreparedStatement ps = con.prepareStatement(sql))
                    {
                        ps.setString(1, codigo);
                        ps.executeUpdate();
                    }
                }

                con.commit();
            }
            catch (SQLException e)
            {
                con.rollback();
                throw e;
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void actualizarEstado(String codigo, String estado)
    {
        String sql = """
                UPDATE producto_musical
                SET estado = ?
                WHERE codigo = ?
                AND (
                    (estado = 'Disponible' AND ? = 'Reservado')
                    OR
                    (estado = 'Reservado' AND ? = 'Vendido')
                )
                """;

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, estado);
            ps.setString(2, codigo);
            ps.setString(3, estado);
            ps.setString(4, estado);

            if (ps.executeUpdate() == 0)
            {
                throw new IllegalArgumentException("Cambio de estado no válido o producto inexistente");
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException(e);
        }
    }
}