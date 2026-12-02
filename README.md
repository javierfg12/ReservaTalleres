# ReservaTalleres — Práctica 3

Proyecto Android Studio en Java. Se ha conservado el proyecto original, su paquete `com.example.reservatalleres`, su configuración de Gradle y la estructura de la primera pantalla, simplificando su código y sus XML.

## Abrir y ejecutar

1. Descomprimir el ZIP.
2. En Android Studio, seleccionar **File > Open** y abrir la carpeta `ReservaTalleres` (contiene `settings.gradle.kts`).
3. Sincronizar Gradle. Se mantiene la configuración original: compileSdk/targetSdk 37, minSdk 24, AGP 9.5.3, Gradle 9.6.0 y Java 11 para el código fuente. Si Android Studio solicita instalar el SDK o JDK correspondiente al proyecto, seguir el asistente de sincronización.
4. Seleccionar un dispositivo o emulador y pulsar Run (app).

## Funcionamiento

- `MainActivity.java` / `activity_main.xml`: datos personales, preferencias, validación y limpieza. Envía un objeto `Reserva` a la segunda pantalla.
- `ReservaActivity.java` / `activity_reserva.xml`: taller, modalidad, servicios, plazas, fecha, hora y condiciones. Valida y envía el objeto actualizado al resumen. Anterior devuelve el objeto a la primera pantalla con los valores de la reserva, incluso si aún no están completos.
- `ResumenActivity.java` / `activity_resumen.xml`: lee el objeto recibido, muestra ambos bloques y simula el envío con un Toast. Volver cierra el resumen y recupera la segunda pantalla, cuyos controles se conservan.
- `Reserva.java`: POJO con atributos privados, constructor, getters y setters; implementa Serializable.
- `AndroidManifest.xml`: registra las tres actividades.

Se emplea la **opción B (Intent y clase modelo Serializable)**, como en LoginConPOJO (Auth). Se usan `findViewById`, `View.OnClickListener`, `startActivity`, `putExtra`, `getSerializableExtra`, atributos privados, getters/setters, condicionales y Toast. Continuar y Anterior intercambian el modelo con un Intent y cierran la actividad anterior con `finish()` para no acumular pantallas. Revisar reserva abre el resumen y Volver lo cierra con `finish()`, dejando la segunda pantalla intacta. Para regresar a los datos personales conservando el borrador se debe utilizar Anterior; el botón Atrás del sistema desde la segunda pantalla sale de la aplicación. No se utiliza ActivityResultLauncher, callbacks de retroceso, guardado manual de estado ni estilos XML propios.

Los controles obligatorios del enunciado requieren sus métodos nativos (`isChecked`, `setChecked`, `getSelectedItemPosition`, `setSelection`, `getCheckedRadioButtonId`, `check`, `clearCheck`, métodos de fecha/hora, `clearFocus` y `setIs24HourView`). Se usa un array de textos para las opciones del Spinner, métodos básicos de String para validar el correo y try/catch de NumberFormatException para impedir que un número vacío o demasiado grande cierre la aplicación. Estos detalles no aparecen necesariamente en los ejemplos entregados del profesor. No se utiliza Firebase, base de datos, SharedPreferences, Compose ni ConstraintLayout en los formularios.

La validación de correo comprueba el formato habitual (usuario, @ y dominio con extensión); no verifica la existencia de la dirección. No se han incluido mejoras opcionales.

## Pruebas que debéis hacer en el emulador

Se han revisado la sintaxis Java, los XML y sus identificadores. Se han probado las validaciones, el intercambio serializado, los botones y el resumen mediante una simulación Java de los controles (sin SDK Android). Esta tabla es una guía para repetir las comprobaciones en Android Studio, no una prueba de ejecución en emulador.

| Prueba | Resultado esperado |
|---|---|
| Nombre vacío | Error, no avanza |
| Correo inválido | Error, no avanza |
| Teléfono vacío | Error, no avanza |
| Datos personales válidos | Abre la segunda pantalla |
| Spinner en primera opción | Toast de error, no avanza |
| Sin modalidad | Toast de error, no avanza |
| Plazas vacías, 0, 11 o número demasiado grande | Error, no avanza |
| Plazas 1 y 10 | Admitidas si el resto es válido |
| Condiciones sin marcar | Toast de error, no avanza |
| Reserva válida | Abre el resumen con los datos reales |
| Fecha y hora | Se muestran en dd/mm/aaaa y HH:mm, con mes correcto |
| Volver desde el resumen | Se conservan todos los campos de reserva |
| Anterior desde la segunda pantalla | Se conservan datos personales; al continuar se recupera la reserva |
| Modificar datos y volver al resumen | Se muestran los nuevos valores |
| Limpiar en la primera pantalla | Borra datos personales y preferencias, sin borrar los de la reserva |
| Limpiar en la segunda pantalla | Restablece selección, modalidad, extras, plazas, fecha/hora iniciales y condiciones |
| Enviar reserva | Toast «Reserva enviada correctamente» |

## Entrega de clase

El enunciado también pide subir el proyecto a GitHub, añadir al profesor como colaborador y elaborar una memoria con capturas del XML, Java, las pantallas, el Toast y la organización del equipo. Las capturas deben obtenerse ejecutando esta aplicación; el reparto y valoración del equipo deben completarse con sus integrantes y trabajo reales.
