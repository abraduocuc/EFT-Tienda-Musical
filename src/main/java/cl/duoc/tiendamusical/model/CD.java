package cl.duoc.tiendamusical.model;

public class CD extends ProductoMusical
{
    private int cantidadCanciones;
    private boolean edicionDeluxe;

    public CD()
    {
    }

    public CD(String codigo, String nombreAlbum, String artista,
              String generoMusical, int anioLanzamiento,
              double precioBase, String estado, Proveedor proveedor,
              int cantidadCanciones, boolean edicionDeluxe)
    {
        super(codigo, nombreAlbum, artista, generoMusical,
                anioLanzamiento, precioBase, estado, proveedor);

        setCantidadCanciones(cantidadCanciones);
        this.edicionDeluxe = edicionDeluxe;
    }

    public int getCantidadCanciones()
    {
        return cantidadCanciones;
    }

    public void setCantidadCanciones(int cantidadCanciones)
    {
        if (cantidadCanciones < 1 || cantidadCanciones > 50)
        {
            throw new IllegalArgumentException("Debe tener entre 1 y 50 canciones");
        }

        this.cantidadCanciones = cantidadCanciones;
    }

    public boolean isEdicionDeluxe()
    {
        return edicionDeluxe;
    }

    public void setEdicionDeluxe(boolean edicionDeluxe)
    {
        this.edicionDeluxe = edicionDeluxe;
    }

    @Override
    public double calcularPrecioFinal()
    {
        if (edicionDeluxe)
        {
            return getPrecioBase() * 1.10;
        }

        return getPrecioBase();
    }
}