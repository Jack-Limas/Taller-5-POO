Respuestas del Taller

1. ¿Qué atributos decidieron proteger y por qué?

Los atributos protegidos fueron todos los pertenecientes a las clases del modelo, especialmente en la clase Pago: id, monto, fecha, estado y pedido, así como los atributos id y descripcion en la clase Pedido.

Se decidió protegerlos declarándolos como privados para garantizar el principio de encapsulamiento. Esto permite controlar el acceso a los datos internos del objeto y evitar modificaciones indebidas desde otras capas del sistema. De esta manera, los cambios en el estado del objeto solo pueden realizarse mediante métodos controlados que respeten las reglas del negocio.

2. ¿Por qué el estado no debe tener setter público?

El atributo estado representa la condición del pago (por ejemplo, PENDIENTE o PROCESADO). No debe tener un setter público porque su modificación debe estar sujeta a reglas de negocio específicas.

Permitir un setter público implicaría que cualquier parte del sistema podría cambiar el estado arbitrariamente, lo que podría generar inconsistencias lógicas, como marcar un pago como procesado sin haber pasado por el procedimiento correspondiente. Por ello, el cambio de estado se realiza únicamente mediante el método procesarPago(), que garantiza el control del flujo correcto del proceso.

3. ¿Qué ventaja tiene declarar métodos sin modificador (default)?

Declarar un método sin modificador de acceso (package-private o default) permite que este sea accesible únicamente dentro del mismo paquete.

Esto mejora el encapsulamiento por capas, ya que evita que otras capas del sistema, como el controlador, accedan directamente a métodos que deben ser utilizados únicamente dentro del servicio. En nuestro caso, el método buscarPorId() fue declarado sin modificador para que solo pueda ser usado dentro del paquete service, manteniendo así una arquitectura limpia y controlada.

4. ¿Qué pasaría si todos los atributos fueran públicos?

Si todos los atributos fueran públicos, se perdería completamente el principio de encapsulamiento. Cualquier clase podría modificar directamente los valores internos de los objetos, sin respetar las reglas de negocio.

Esto generaría riesgos como:

Modificar el monto sin validación.

Cambiar el estado sin procesar correctamente el pago.

Alterar la fecha manualmente.

Romper la coherencia del sistema.

En consecuencia, el sistema sería frágil, inseguro y difícil de mantener.

5. ¿Dónde debe vivir la lógica de negocio y por qué?

La lógica de negocio debe residir principalmente en el modelo y en la capa de servicio.

En nuestro proyecto:

La validación del monto y el cambio de estado se encuentran en la clase Pago.

La gestión de la colección de pagos se encuentra en PagoService.

Esto permite que el controlador se limite a recibir solicitudes y devolver respuestas, sin mezclar responsabilidades. Separar la lógica de negocio garantiza una arquitectura más limpia, mantenible y escalable.

Integrantes:
Juan David Maya Benavides
Jack Anderson Limas Solarte