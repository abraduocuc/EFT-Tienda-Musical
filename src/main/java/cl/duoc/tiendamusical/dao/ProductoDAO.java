package cl.duoc.tiendamusical.dao;

import cl.duoc.tiendamusical.model.ProductoMusical;
import java.util.List;

public interface ProductoDAO
{
    void guardar(ProductoMusical producto);

    List<ProductoMusical> listar();

    void eliminar(String codigo);

    void actualizarEstado(String codigo, String estado);
}