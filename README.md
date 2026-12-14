# Laboratorio Clínica Veterinaria

**¿Qué pasa si hago `new Mascota("Luna", 3, "Carlos")`?** No deja. Java marca el error apenas lo escribes, antes de ejecutar, porque Mascota es abstracta y no se pueden crear objetos de ella.

**¿Por qué los atributos de Mascota son protected?** Para que Canino, Felino y Pajaro los puedan usar directo. Si fueran private las hijas no los verían, y si fueran public cualquiera los podría cambiar desde afuera.

**¿Por qué la tarifa de atención no se puede escribir en Mascota?** Porque cada especie cobra distinto. Mascota no sabe cuánto cobrar, por eso solo lo declara y cada hija lo resuelve.

**Preguntas de las subclases** Cada una tiene su propio dato además de los heredados (`tipoRaza`, `estaEsterilizado` y `masaEnGramos`). Al constructor del padre se le llama con `super(...)`. La anotación que se usa es `@Override`. Y Java obliga a escribir la tarifa de atención porque en Mascota está como abstracta y si no se escribe la clase no compila.

**¿Por qué Inmunizable es una interfaz y no un método en Mascota?** Porque no todas las mascotas se vacunan, el pájaro, por ejemplo, no. Si estuviera en Mascota todas tendrían que hacerlo. Con la interfaz, si mañana se vacunan peces o reptiles, solo se les agrega y ya.

**¿Por qué CentroVeterinario puede implementar Protegible sin ser una mascota?** Porque una interfaz no pide ser de ninguna familia, solo pide cumplir los métodos. La herencia dice lo que algo es y la interfaz dice lo que algo puede hacer.

**Mapa del sistema**

| Clase | Extiende | Implementa | Abstracta |
| --- | --- | --- | --- |
| Mascota | nada | nada | Sí |
| Canino | Mascota | Inmunizable y Protegible | No |
| Felino | Mascota | Inmunizable y Protegible | No |
| Pajaro | Mascota | nada | No |
| Lagomorfo | Mascota | nada | No |
| CentroVeterinario | nada | Protegible | No |

**¿Cómo sabe `mostrarResumen()` qué tarifa mostrar si está en el padre?** Porque Java mira el objeto real que hay en ese momento. Si es un canino usa la tarifa del canino, si es un felino la del felino, y así.

**¿Por qué el pájaro no puede llamar `aplicarInmunizacion()`?** Porque Pajaro no tiene ese método. Si lo intentas, el compilador dice que no encuentra el método (`cannot find symbol`).

**¿Por qué el canino cabe en `Mascota[]` y también en `Protegible[]`?** Porque el canino es una Mascota y además cumple con Protegible. En el primer arreglo se ve como paciente de la clínica y en el segundo como algo que se puede proteger.

**¿Cuántas líneas cambié para agregar Lagomorfo?** En el estado actual del proyecto, Lagomorfo ya está creado y Main ya agrega `pacienteOrejon` al arreglo `pacientes`; no se puede determinar cuántas líneas se cambiaron originalmente solo mirando el código actual.
