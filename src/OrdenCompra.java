import java.util.Date;

public class OrdenCompra {

    private Integer id;
    private String descripcion;
    private Date fecha;
    private Cliente cliente;
    private Producto[]  productos = new Producto[4];

    private static int ultimoId;

    /*
    Construtores
     */
    public OrdenCompra(String descripcion) {
        this.id = ++ultimoId;
        this.descripcion = descripcion;
    }
    /*
    Getter and Setter
     */
    public Integer getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto[] getProductos() {
        return productos;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    /*
    Métodos
     */
    public void addProducto(Producto producto) {
        for (int i = 0; i < productos.length; i++) {
            if (productos[i] == null) {
                productos[i] = producto;
                break;
            }
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto producto : productos) {
            if (producto != null) {
                total += producto.getPrecio();
            }
        }
        return total;
    }
    public String detalle(){
        String detalle = "El id de la Orden es:  " + this.id +
                "\nLa descripcion de la Orden es: " + this.descripcion +
                "\nLa fecha de la Orden es: " + this.fecha +
                "\nEl cliente de la Orden es: " + this.cliente.getNombre() +
                "\nEl apellido del cliente es: " + this.cliente.getApellido() +
                "\nLos productos de la Orden son: ";
        for (Producto producto : productos) {
            if (producto != null) {
                detalle += "\n\t" + producto.getNombre() + " - " + producto.getFabricante() + " - " + producto.getPrecio();
            }

        }
        detalle +=  "\nEl total de la Orden es: " + this.calcularTotal() +
                "\n--------------------------------------------------";
        return detalle;
    }
}
