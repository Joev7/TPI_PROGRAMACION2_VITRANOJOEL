# Food Store – Sistema de Gestión de Pedidos de Comida (Consola)

Trabajo Práctico Integrador – **Programación 2** – Tecnicatura Universitaria en Programación (UTN)

Aplicación de consola en Java 21 para la gestión de categorías, productos, usuarios y pedidos de un
negocio de comidas, desarrollada con Programación Orientada a Objetos. Todo el almacenamiento es
**en memoria**, usando Colecciones (no requiere base de datos).

## Requisitos

- JDK 21 o superior instalado (`java -version` / `javac -version`).
- No requiere librerías externas ni conexión a base de datos.

## Estructura del proyecto

```
src/
└── integrado/prog2/
    ├── Main.java              (punto de entrada)
    ├── entities/               (Base, Calculable, Categoria, Producto, Usuario, Pedido, DetallePedido)
    ├── enums/                  (Rol, Estado, FormaPago)
    ├── exception/               (excepciones propias)
    ├── service/                 (lógica de negocio / casos de uso)
    └── menu/                    (interacción por consola)
```

## Cómo ejecutar

Desde la raíz del proyecto (donde está la carpeta `src/`):

```bash
# 1. Compilar
find src -name "*.java" > sources.txt
javac -d out @sources.txt

# 2. Ejecutar
java -cp out integrado.prog2.Main
```

También puede compilarse y ejecutarse directamente desde un IDE (IntelliJ IDEA, Eclipse, VS Code
con extensión de Java) abriendo la carpeta `src/` como código fuente y ejecutando `Main.java`.

## Uso

Al iniciar se muestra el menú principal:

```
=== SISTEMA DE PEDIDOS (FOOD STORE) ===
1. Categorías
2. Productos
3. Usuarios
4. Pedidos
0. Salir
```

Cada opción abre un submenú con las operaciones CRUD (Listar / Crear / Editar / Eliminar). Las
bajas son siempre lógicas (soft delete): el registro no se borra de la colección, solo se marca
`eliminado = true` y deja de listarse.

Para crear un **Pedido** primero se selecciona un usuario existente y la forma de pago, y luego se
van agregando 1 a N detalles (producto + cantidad). Si algún detalle falla (por ejemplo, por falta
de stock) se cancela toda el alta del pedido y se restituye el stock ya descontado, para no dejar
datos inconsistentes en memoria.

## Enlaces obligatorios

- 🎥 Video demostrativo: **[COMPLETAR ENLACE AQUÍ]**
- 📄 Documentación PDF: **[COMPLETAR ENLACE AQUÍ o ver `documentacion/Informe_TPI_FoodStore.pdf` en la raíz del repositorio]**

## Autor

Joel Vitrano (Joe) – Tecnicatura Universitaria en Programación – UTN
