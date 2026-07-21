# Optimización de un sistema de gestión de pedidos

El sistema de gestión de pedidos de una tienda online necesita ser optimizado para manejar un alto volumen de transacciones. El sistema debe ser capaz de registrar pedidos, gestionar el inventario y procesar pagos de manera eficiente. Cada pedido tiene un identificador único, una lista de productos con sus cantidades y un estado (pendiente, procesado, enviado, entregado). El inventario debe actualizarse en tiempo real y no debe permitir productos con stock negativo.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Dominio de estructuras de datos para resolución de problemas |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Registro de pedidos

**Objetivo:** Implementar la funcionalidad para registrar nuevos pedidos y actualizar el inventario.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Cada pedido debe tener un identificador único, una lista de productos con sus cantidades y un estado inicial de 'pendiente'.
- El inventario debe actualizarse restando la cantidad de productos solicitados.
- No debe permitir registrar pedidos con productos que no existan en el inventario o con stock insuficiente.

**Entregable:** Sistema capaz de registrar pedidos y actualizar el inventario.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar los datos para facilitar la gestión de pedidos y el inventario.
- Piensa en cómo manejar los casos en los que un producto no está disponible en el inventario.

</details>

### Fase 2: Gestión de estados de pedidos

**Objetivo:** Implementar la funcionalidad para cambiar el estado de los pedidos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Los estados de los pedidos pueden ser 'pendiente', 'procesado', 'enviado' y 'entregado'.
- Debes asegurarte de que los cambios de estado sean coherentes y que no se permitan transiciones inválidas (por ejemplo, de 'enviado' a 'pendiente').

**Entregable:** Sistema capaz de cambiar el estado de los pedidos de manera coherente.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo modelar las transiciones de estado para evitar inconsistencias.
- Considera los posibles edge cases en las transiciones de estado.

</details>

### Fase 3: Procesamiento de pagos

**Objetivo:** Implementar la funcionalidad para procesar pagos y actualizar el estado de los pedidos.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Cada pago debe tener un identificador único y estar asociado a un pedido.
- El estado del pedido debe cambiar a 'procesado' una vez que el pago se haya completado con éxito.
- Debes manejar los casos en los que el pago falla y asegurarte de que el estado del pedido no cambie.

**Entregable:** Sistema capaz de procesar pagos y actualizar el estado de los pedidos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo modelar la relación entre pagos y pedidos.
- Piensa en cómo manejar los fallos en el procesamiento de pagos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Cómo definirías la estructura de datos utilizada para representar un pedido?
- **paraQueSirve**: ¿Para qué sirve la gestión de estados en el sistema de pedidos?
- **comoSeUsa**: ¿Cómo se utiliza el inventario para validar los pedidos?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir al registrar un pedido y cómo los manejas?
- **queDecisionesImplica**: ¿Qué decisiones importantes tomaste al diseñar la funcionalidad de procesamiento de pagos?

## Criterios de Evaluacion

- Implementación de la funcionalidad para registrar pedidos y actualizar el inventario.
- Implementación de la funcionalidad para cambiar el estado de los pedidos.
- Implementación de la funcionalidad para procesar pagos y actualizar el estado de los pedidos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
