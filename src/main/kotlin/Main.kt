import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val port = System.getenv("PORT")?.toInt() ?: 8080
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", port), 0)
    server.createContext("/") { exchange ->
        try {
            val (status, contentType, body) = when (exchange.requestURI.path) {
                "/" -> Triple(200, "text/html", homePage)
                "/health" -> Triple(200, "text/plain", "ok")
                else -> Triple(404, "text/plain", "Página no encontrada")
            }
            exchange.responseHeaders.set("Content-Type", "$contentType; charset=utf-8")
            if (exchange.requestMethod == "HEAD") {
                exchange.sendResponseHeaders(status, -1)
            } else {
                val bytes = body.toByteArray(Charsets.UTF_8)
                exchange.sendResponseHeaders(status, bytes.size.toLong())
                exchange.responseBody.write(bytes)
            }
        } finally {
            exchange.close()
        }
    }
    server.start()
    println("Chispa está escuchando en el puerto $port")
}

private val homePage = """
    <!doctype html>
    <html lang="es">
    <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Chispa</title>
        <style>
            body {
                margin: 0;
                background: #fff7e8;
                color: #281b12;
                font: 1rem/1.5 system-ui, sans-serif;
            }
            main {
                box-sizing: border-box;
                width: min(42rem, 100% - 2rem);
                margin: clamp(2rem, 12vh, 8rem) auto;
                padding: clamp(1.5rem, 6vw, 4rem);
                border: 1px solid #e3cab1;
                border-radius: 1.5rem;
                background: #fffdf8;
            }
            h1 { margin: 0; font-size: clamp(2.75rem, 12vw, 5rem); line-height: 1; }
            p { margin: 1.5rem 0 0; }
            strong { color: #285632; }
        </style>
    </head>
    <body>
        <main>
            <h1>Chispa</h1>
            <p><strong>Servicio activo</strong></p>
        </main>
    </body>
    </html>
""".trimIndent()
