package cl.duoc.tiendamusical.repository;

import cl.duoc.tiendamusical.dao.ProductoDAO;
import cl.duoc.tiendamusical.dao.ProductoDAOImpl;
import cl.duoc.tiendamusical.model.ProductoMusical;
import java.util.List;

public class ProductoRepositoryImpl implements ProductoRepository
{
    private ProductoDAO dao = new ProductoDAOImpl();

    @Override
    public void guardar(ProductoMusical producto)
    {
        dao.guardar(producto);
    }

    @Override
    public List<ProductoMusical> listar()
    {
        return dao.listar();
    }

    @Override
    public void eliminar(String codigo)
    {
        dao.eliminar(codigo);
    }

    @Override
    public void actualizarEstado(String codigo, String estado)
    {
        dao.actualizarEstado(codigo, estado);
    }
}