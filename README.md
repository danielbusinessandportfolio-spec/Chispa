# Chispa

Servicio web en Kotlin/JVM con una interfaz adaptable a móviles y una visualización interactiva en WebGL. WebGL se ejecuta en el navegador. Si el navegador no ofrece WebGL, la página usa una animación sencilla en Canvas 2D.

## Despliegue en Render

1. En Render, elige **New → Web Service**.
2. Conecta GitHub y selecciona **Chispa** y la rama `main`.
3. Selecciona **Docker**. Usa el `Dockerfile` de la raíz y configura `/health` en **Health Check Path**.
4. Elige el plan y crea el servicio. Render asigna el puerto mediante la variable `PORT`.
5. Con los despliegues automáticos activados, los nuevos commits a `main` inician otro despliegue. Revisa **Events** y **Logs**.

La página limita el tamaño de renderizado en pantallas de alta densidad, admite interacción táctil y respeta la opción de movimiento reducido del dispositivo.
