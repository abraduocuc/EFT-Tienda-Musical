package cl.duoc.tiendamusical.model;

public class Vinilo extends ProductoMusical
{
    private int tamanio;
    private int velocidad;

    public Vinilo()
    {
    }

    public Vinilo(String codigo, String nombreAlbum, String artista,
                  String generoMusical, int anioLanzamiento,
                  double precioBase, String estado, Proveedor proveedor,
                  int tamanio, int velocidad)
    {
        super(codigo, nombreAlbum, artista, generoMusical,
                anioLanzamiento, precioBase, estado, proveedor);

        setTamanio(tamanio);
        setVelocidad(velocidad);
    }

    public int getTamanio()
    {
        return tamanio;
    }

    public void setTamanio(int tamanio)
    {
        if (tamanio != 7 && tamanio != 10 && tamanio != 12)
        {
            throw new IllegalArgumentException("Tamaño no válido");
        }

        this.tamanio = tamanio;
    }

    public int getVelocidad()
    {
        return velocidad;
    }

    public void setVelocidad(int velocidad)
    {
        if (velocidad != 33 && velocidad != 45 && velocidad != 78)
        {
            throw new IllegalArgumentException("Velocidad no válida");
        }

        this.velocidad = velocidad;
    }

    @Override
    public double calcularPrecioFinal()
    {
        return getPrecioBase() * 1.20;
    }
}