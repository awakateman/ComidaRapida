public class objComidaRapida{
    private int TipoComida;
    private int Tamano;
    private Double Precio;
    private int Cantidad;
    private Double TotalPagar;
    private String Descripcion;
    private String Notas;
    //vamos a crear los constructores
    public objComidaRapida(int tipoComida, int tamano, Double precio, int cantidad, Double totalPagar,
            String descripcion, String notas) {
        TipoComida = tipoComida;
        Tamano = tamano;
        Precio = precio;
        Cantidad = cantidad;
        TotalPagar = totalPagar;
        Descripcion = descripcion;
        Notas = notas;
    }

    public objComidaRapida() {
    }

    public int getTipoComida() {
        return TipoComida;
    }

    public void setTipoComida(int tipoComida) {
        TipoComida = tipoComida;
    }

    public int getTamano() {
        return Tamano;
    }

    public void setTamano(int tamano) {
        Tamano = tamano;
    }

    public Double getPrecio() {
        return Precio;
    }

    public void setPrecio(Double precio) {
        Precio = precio;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public Double getTotalPagar() {
        return TotalPagar;
    }

    public void setTotalPagar(Double totalPagar) {
        TotalPagar = totalPagar;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public String getNotas() {
        return Notas;
    }

    public void setNotas(String notas) {
        Notas = notas;
    }
    
    
}