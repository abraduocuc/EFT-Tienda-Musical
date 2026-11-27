package cl.duoc.tiendamusical.model;

public abstract class ProductoMusical implements Vendible
{
    private String codigo;
    private String nombreAlbum;
    private String artista;
    private String generoMusical;
    private int anioLanzamiento;
    private double precioBase;
    private String estado;
    private Proveedor proveedor;

    public ProductoMusical(String codigo, String nombreAlbum,
                           String artista, String generoMusical,
                           int anioLanzamiento, double precioBase,
                           String estado, Proveedor proveedor)
    {
        setCodigo(codigo);
        this.nombreAlbum = nombreAlbum;
        this.artista = artista;
        this.generoMusical = generoMusical;
        this.anioLanzamiento = anioLanzamiento;
        setPrecioBase(precioBase);
        setEstado(estado);
        this.proveedor = proveedor;
    }

    public ProductoMusical()
    {
    }

    public String getCodigo()
    {
        return codigo;
    }

    public void setCodigo(String codigo)
    {
        if (codigo == null || !codigo.matches("[A-Z]{3}-[0-9]{4}"))
        {
            throw new IllegalArgumentException("Código no válido");
        }

        this.codigo = codigo;
    }

    public String getNombreAlbum()
    {
        return nombreAlbum;
    }

    public void setNombreAlbum(String nombreAlbum)
    {
        this.nombreAlbum = nombreAlbum;
    }

    public String getArtista()
    {
        return artista;
    }

    public void setArtista(String artista)
    {
        this.artista = artista;
    }

    public String getGeneroMusical()
    {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical)
    {
        this.generoMusical = generoMusical;
    }

    public int getAnioLanzamiento()
    {
        return anioLanzamiento;
    }

    public void setAnioLanzamiento(int anioLanzamiento)
    {
        this.anioLanzamiento = anioLanzamiento;
    }

    public double getPrecioBase()
    {
        return precioBase;
    }

    public void setPrecioBase(double precioBase)
    {
        if (precioBase <= 0)
        {
            throw new IllegalArgumentException("Precio no válido");
        }

        this.precioBase = precioBase;
    }

    public String getEstado()
    {
        return estado;
    }

    public void setEstado(String estado)
    {
        if (!"Disponible".equals(estado) &&
                !"Reservado".equals(estado) &&
                !"Vendido".equals(estado))
        {
            throw new IllegalArgumentException("Estado no válido");
        }

        this.estado = estado;
    }

    public Proveedor getProveedor()
    {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor)
    {
        this.proveedor = proveedor;
    }
}