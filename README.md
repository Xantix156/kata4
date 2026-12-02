# Kata 4 - Servicio web de números primos

## Objetivo

Crear un servicio web con Javalin que calcule los primeros números primos y devuelva el resultado como texto JSON generado con Gson. La aplicación separa el cálculo, la entrada HTTP y la serialización mediante puertos y adaptadores.

## Requisitos

- JDK 25.
- Maven para compilar desde terminal, o IntelliJ IDEA con soporte Maven.
- Javalin 7.2.4, Gson 2.15.0 y SLF4J Simple 2.0.20, gestionados por Maven.

## Estructura del proyecto

- `Series`: modelo que almacena los valores de la serie.
- `UseCase`: interfaz común para ejecutar un caso de uso.
- `Input` y `Output`: puertos para obtener los datos de entrada y acceder al resultado.
- `SeriesSerializer`: puerto para convertir una serie a texto.
- `CalculatePrimeSeriesUseCase`: obtiene la cantidad solicitada y calcula los números primos.
- `ContextInput`: adaptador que lee el parámetro de consulta desde el contexto de Javalin.
- `GsonSeriesSerializer`: adaptador que convierte los valores de la serie a JSON con Gson.
- `Main`: arranca el servidor, registra la ruta y conecta los componentes.




El servidor escucha en el puerto `8080`. Para detenerlo, interrumpir el proceso en la terminal.

## Petición y respuesta

La operación disponible es `GET /prime`. El parámetro de consulta obligatorio `n` indica cuántos números primos se desean obtener y debe ser un entero entre 0 y 1000, incluidos.

```text
http://localhost:8080/prime?n=5
```

El cuerpo esperado es un array serializado como JSON:

```json
[2,3,5,7,11]
```

Con `n=0` el resultado es `[]`. El servicio calcula los primos a partir de 2 y no conserva datos entre peticiones.

Si `n` falta, no es un entero o está fuera del intervalo, la respuesta tiene estado HTTP `400` y cuerpo JSON:

```json
{"error":"El parámetro n debe ser un entero entre 0 y 1000"}
```


## Vídeo explicativo

https://youtu.be/8IGM41yhrfM
