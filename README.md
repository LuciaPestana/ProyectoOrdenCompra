# ProyectoOrdenCompra

Ejercicio de POO en Java que modela un sistema de órdenes de compra con clientes y productos.

## Estructura del proyecto

```
ProyectoOrdenCompra/
├── src/
│   ├── OrdenCompra.java
│   ├── Cliente.java
│   ├── Producto.java
│   └── EjemploOrdenes.java
```

## Clases

### `Producto`
Representa un producto con fabricante, nombre y precio.

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `fabricante` | `String` | Fabricante del producto |
| `nombre` | `String` | Nombre del producto |
| `precio` | `int` | Precio del producto |

- Constructor: inicializa los tres atributos
- Solo getters (sin setters)

---

### `Cliente`
Representa un cliente con nombre y apellido.

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `nombre` | `String` | Nombre del cliente |
| `apellido` | `String` | Apellido del cliente |

- Constructor: inicializa los dos atributos
- Solo getters (sin setters)

---

### `OrdenCompra`
Clase principal que agrupa cliente, fecha y hasta 4 productos.

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | `Integer` | Identificador autoincremental |
| `descripcion` | `String` | Descripción de la orden |
| `fecha` | `Date` | Fecha de la orden |
| `cliente` | `Cliente` | Cliente asociado |
| `productos` | `Producto[4]` | Array de hasta 4 productos |

**Métodos destacados:**

- `addProducto(Producto producto)` — añade un producto al primer hueco libre del array
- `calcularTotal()` — devuelve la suma de precios de todos los productos
- `detalle()` — devuelve un String con toda la información de la orden

**Reglas:**
- El `id` se autoincrementa con un campo `static`
- Solo se pueden añadir productos con `addProducto()`, no en el constructor ni con setter
- Solo existen setters para `cliente` y `fecha`

---

### `EjemploOrdenes`
Clase con el método `main`. Crea 3 órdenes con distintos productos e imprime el detalle de cada una.

| Orden | Descripción | Cliente |
|-------|-------------|---------|
| orden1 | Productos de tecnología | Juan Pérez |
| orden2 | Productos del hogar | Miguel Pérez |
| orden3 | Productos de deportes | Carlos González |

## Ejemplo de salida

```
El id de la Orden es: 1
La descripcion de la Orden es: Orden de productos de tecnología
La fecha de la Orden es: Mon Jun 29 ...
El cliente de la Orden es: Juan
El apellido del cliente es: Pérez
Los productos de la Orden son:
    Laptop - Lenovo - 800
    Monitor - Samsung - 200
    Mouse - Logitech - 50
    iPhone - Apple - 1000
El total de la Orden es: 2050.0
--------------------------------------------------
```

## Conceptos practicados

- Composición de clases (`OrdenCompra` tiene `Cliente` y `Producto[]`)
- Atributo `static` para autoincremento de ID
- Arrays de objetos
- Encapsulación (getters/setters selectivos)
- Recorrido de arrays con `foreach`
