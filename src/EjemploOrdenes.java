import java.util.Date;

public class EjemploOrdenes {

    public static void main(String[] args) {
        Producto producto1 = new Producto("Lenovo", "Laptop", 800);
        Producto producto2 = new Producto("Samsung", "Monitor", 200);
        Producto producto3 = new Producto("Logitech", "Mouse", 50);
        Producto producto4 = new Producto("Apple", "iPhone", 1000);

        Producto producto5 = new Producto("Bosch", "Lavadora", 500);
        Producto producto6 = new Producto("LG", "Frigorífico", 700);
        Producto producto7 = new Producto("Philips", "Aspiradora", 150);
        Producto producto8 = new Producto("Dyson", "Secador", 300);


        Producto producto9 = new Producto("Nike", "Zapatillas", 120);
        Producto producto10 = new Producto("Adidas", "Camiseta", 40);
        Producto producto11 = new Producto("Decathlon", "Bicicleta", 350);
        Producto producto12 = new Producto("GoPro", "Cámara", 250);

        OrdenCompra orden1 = new OrdenCompra("Orden de productos de tecnología");
        orden1.addProducto(producto1);
        orden1.addProducto(producto2);
        orden1.addProducto(producto3);
        orden1.addProducto(producto4);
        Cliente juan = new Cliente("Juan", "Pérez");
        orden1.setCliente(juan);
        orden1.setFecha(new Date());
        System.out.println(orden1.detalle());
        System.out.println();

        OrdenCompra orden2 = new OrdenCompra("Orden de productos de Hogar");
        orden2.addProducto(producto5);
        orden2.addProducto(producto6);
        orden2.addProducto(producto7);
        orden2.addProducto(producto8);
        Cliente miguel = new Cliente("Miguel", "Pérez");
        orden2.setCliente(miguel);
        orden2.setFecha(new Date());
        System.out.println(orden2.detalle());
        System.out.println();

        OrdenCompra orden3 = new OrdenCompra("Orden de productos de Deportes");
        orden3.addProducto(producto9);
        orden3.addProducto(producto10);
        orden3.addProducto(producto11);
        orden3.addProducto(producto12);
        Cliente carlos = new Cliente("Carlos", "González");
        orden3.setCliente(carlos);
        orden3.setFecha(new Date());
        System.out.println(orden3.detalle());
        System.out.println();
    }
}
