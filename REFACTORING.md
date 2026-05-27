# Informe de Refactorización - Semana 1
**Proyecto:** Feria de Emprendedores
**Materia:** Metodologías de Sistemas II (TPI)

Este documento detalla los code smells identificados en el código base inicial y las refactorizaciones aplicadas de acuerdo a los requerimientos de la **Semana 1**.

---

## 🔍 1. Code Smells Detectados

1. **Nombres Crípticos / Poco Descriptivos (Cryptic Names):**
   * *Ubicación:* Clases `Emprendedor`, `Validadores`, `Reportes`.
   * *Descripción:* Se utilizaban variables con una sola letra o abreviaturas muy breves (ej. `n` para nombre, `t` para teléfono, `m` para email, `cat` para categoría, `prods` para productos). Esto dificultaba comprender el propósito del código a primera vista.

2. **Violación del Principio de Responsabilidad Única (SRP Violation):**
   * *Ubicación:* `Emprendedor.mostrarInfoYValidar()`.
   * *Descripción:* El método tenía dos responsabilidades muy distintas: formatear el texto para mostrar la información del emprendedor (responsabilidad de presentación) y validar si sus campos cumplían con las reglas de negocio (responsabilidad de validación).

3. **Código Duplicado (Duplicated Code):**
   * *Ubicación:* `Emprendedor.validarCompleto()` y `Validadores.validarEmprendedorCompleto()`.
   * *Descripción:* Ambos métodos contenían la misma lógica para validar si un emprendedor era válido.
   * *Ubicación:* `Producto.java` (`hayStockBajo()` e `isStockBajo()`).
   * *Descripción:* Ambos métodos realizaban exactamente la misma comparación (`stock < 5`).
   * *Ubicación:* `Reportes.imprimirResumenEjecutivo()`.
   * *Descripción:* Se calculaba manualmente el monto total de ventas recorriendo la lista con un bucle, repitiendo la lógica que ya estaba encapsulada en `calcularVentasTotales()`.
   * *Ubicación:* `GestorFeria.registrarEmprendedorConProductos()`.
   * *Descripción:* Se validaban de forma manual e incompleta los campos del emprendedor, duplicando lógica que ya le corresponde a `Validadores`.

4. **Envidia de Características / Falta de Encapsulación (Feature Envy):**
   * *Ubicación:* `Venta.registrarPagoYActualizarStock(Producto p)` y `GestorFeria.registrarVenta(...)`.
   * *Descripción:* Ambas clases modificaban directamente el atributo público `p.stock` de la clase `Producto` (ej. `p.stock = p.stock - cantidad`). Esto viola la encapsulación y el principio *"Tell, Don't Ask"* (Dile, no preguntes), ya que el estado del producto debe ser modificado por él mismo.

---

## 🛠️ 2. Refactorizaciones Aplicadas

1. **Renombrado de Variables (Nomenclatura Clara):**
   * Se renombraron todas las variables crípticas a nombres descriptivos e intuitivos (`nombre`, `telefono`, `email`, `categoria`, `productos`) en todo el sistema.

2. **División de Responsabilidades (SRP) en `Emprendedor`:**
   * Se renombró el método `mostrarInfoYValidar()` a `mostrarInfo()`.
   * Se eliminaron los bloques de validación del método.
   * Se delegó la validación a `Validadores.validarEmprendedorCompleto(this)`, dejando a `mostrarInfo()` con la única responsabilidad de preparar la información visual.

3. **Reutilización y Eliminación de Código Duplicado:**
   * Se eliminó el método `validarCompleto()` de `Emprendedor.java`.
   * Se eliminó el método redundante `isStockBajo()` de `Producto.java`, y se simplificó `hayStockBajo()`.
   * En `Validadores.java`, se modificó `validarEmprendedorCompleto()` para llamar a `categoriaPermitida(e.categoria)`.
   * En `Reportes.java`, se reemplazó el bucle redundante en `imprimirResumenEjecutivo` por una llamada a `calcularVentasTotales(gestor)`.
   * En `GestorFeria.java`, se eliminó la validación manual de campos y se delegó en `Validadores.validarEmprendedorCompleto(e)`.

4. **Encapsulación del Stock (Resolución de Feature Envy):**
   * Se creó el método `reducirStock(int cantidad)` y el getter `getStock()` dentro de `Producto.java`.
   * En `Venta.java` y `GestorFeria.java`, se reemplazaron las modificaciones directas a `p.stock` por llamadas a `p.reducirStock(cantidad)`.

---

## 📐 3. Principios SOLID Aplicados

1. **Principio de Responsabilidad Única (SRP - Single Responsibility Principle):**
   * Aplicado al separar la responsabilidad de presentación de la de validación en la clase `Emprendedor`, y al delegar las validaciones del gestor de feria a la clase `Validadores`.
2. **Principio de Don't Repeat Yourself (DRY) / Reutilización:**
   * Al centralizar todas las validaciones en `Validadores` y la sumatoria de facturación en `Reportes`, garantizamos un único punto de cambio ante futuras modificaciones.
3. **Encapsulación y Cohesión:**
   * Al hacer que `Producto` maneje la modificación de su propio stock a través de `reducirStock()`, evitamos que clases externas manipulen su estado interno directamente, mejorando la cohesión.
