# Chispa

Servicio web en Kotlin/JVM con una página adaptable a móviles. La página principal muestra que el servicio responde y `/health` devuelve HTTP 200.

## Despliegue en Render

1. En Render, elige **New → Web Service**.
2. Conecta GitHub y selecciona **Chispa** y la rama `main`.
3. Selecciona **Docker**. Usa el `Dockerfile` de la raíz y configura `/health` en **Health Check Path**.
4. Elige el plan y crea el servicio. Cuando Render termine, abre la dirección que aparece en el panel. Consulta **Events** para el historial de despliegues y **Logs** para la salida del servicio.

Render asigna el puerto mediante la variable `PORT`. Para una prueba local, ejecuta `docker build -t chispa .` y `docker run --rm -p 8080:8080 chispa`. Abre `http://localhost:8080`.
