# ProyectoOrdenCompra

Ejercicio de POO en Java que modela un sistema de órdenes de compra con clientes y productos.

## Estructura del proyecto

    ProyectoOrdenCompra/
    ├── src/
    │   ├── OrdenCompra.java
    │   ├── Cliente.java
    │   ├── Producto.java
    │   └── EjemploOrdenes.java

## Clases

### `Producto`
Fabricante, nombre y precio. Solo getters. Constructor inicializa los tres atributos.

### `Cliente`
Nombre y apellido. Solo getters. Constructor inicializa los dos atributos.

### `OrdenCompra`
Clase principal con id autoincremental, descripción, fecha, cliente y array de 4 productos.

- `addProducto(Producto p)` — añade al primer hueco libre del array
- `calcularTotal()` — suma los precios de todos los productos  
- `detalle()` — devuelve un String con toda la información de la orden
- Solo setters para `cliente` y `fecha`

### `EjemploOrdenes`
Clase `main`. Crea 3 órdenes con productos distintos e imprime el detalle de cada una.

## Conceptos practicados

- Composición de clases
- Atributo `static` para autoincremento de ID
- Arrays de objetos
- Encapsulación
- Recorrido con `foreach`
