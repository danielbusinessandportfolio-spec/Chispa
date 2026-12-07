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
        <meta name="viewport" content="width=device-width, initial-scale=1, viewport-fit=cover">
        <meta name="theme-color" content="#10120f">
        <title>Chispa — un espacio para tus ideas</title>
        <style>
            :root {
                color-scheme: dark;
                font-family: Inter, ui-sans-serif, system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif;
                background: #10120f;
                color: #f4f1e8;
                font-synthesis: none;
            }
            * { box-sizing: border-box; }
            body { margin: 0; min-width: 320px; min-height: 100svh; background: #10120f; }
            button { color: inherit; font: inherit; }
            .shell { width: min(1120px, 100% - 40px); margin: 0 auto; }
            header { height: 80px; display: flex; align-items: center; justify-content: space-between; border-bottom: 1px solid #ffffff16; }
            .brand { display: flex; gap: 11px; align-items: center; font-weight: 720; letter-spacing: -.04em; font-size: 19px; }
            .spark { display: grid; place-items: center; width: 34px; height: 34px; border-radius: 11px; color: #14130d; background: #d4f36a; font-size: 19px; }
            .top-note { color: #999c91; font-size: 13px; }
            main { min-height: calc(100svh - 80px); display: grid; grid-template-columns: 1fr .9fr; align-items: center; gap: 64px; padding: 62px 0 84px; }
            .eyebrow { display: flex; align-items: center; gap: 9px; color: #c9ed70; font-size: 12px; font-weight: 650; letter-spacing: .13em; text-transform: uppercase; }
            .pulse { width: 7px; height: 7px; border-radius: 50%; background: #c9ed70; box-shadow: 0 0 14px #c9ed70a0; }
            h1 { max-width: 560px; margin: 21px 0 18px; font-size: clamp(52px, 7.5vw, 88px); line-height: .98; letter-spacing: -.075em; font-weight: 650; }
            h1 span { color: #c9ed70; }
            .intro { max-width: 440px; color: #a7a99e; font-size: 17px; line-height: 1.65; }
            .actions { display: flex; flex-wrap: wrap; gap: 12px; margin-top: 30px; }
            .button { min-height: 48px; padding: 0 19px; border: 1px solid #ffffff25; border-radius: 12px; background: #ffffff08; cursor: pointer; transition: transform .18s ease, background .18s ease, border-color .18s ease; }
            .button:hover { transform: translateY(-2px); border-color: #ffffff60; background: #ffffff12; }
            .button.primary { color: #15170f; background: #d4f36a; border-color: #d4f36a; font-weight: 650; }
            .button.primary:hover { background: #e0fa85; }
            .button:focus-visible { outline: 3px solid #fff; outline-offset: 3px; }
            .visual { position: relative; min-height: 420px; overflow: hidden; display: grid; place-items: center; border: 1px solid #ffffff19; border-radius: 28px; background: radial-gradient(ellipse at 50% 47%, #292e1c 0%, #171a14 43%, #141612 100%); }
            canvas { position: absolute; inset: 0; width: 100%; height: 100%; touch-action: pan-y; }
            .visual::after { content: ""; position: absolute; inset: 0; pointer-events: none; background: radial-gradient(ellipse at center, transparent 32%, #11130f8a 100%); }
            .visual-label { position: absolute; z-index: 1; bottom: 22px; left: 23px; color: #b6b8ac; font-size: 12px; letter-spacing: .04em; }
            .visual-label b { color: #e4e7d9; font-weight: 550; }
            .hint { position: absolute; z-index: 1; top: 19px; right: 20px; display: flex; align-items: center; gap: 7px; color: #b6b8ac; font-size: 11px; }
            .hint i { width: 6px; height: 6px; background: #c9ed70; border-radius: 50%; }
            .toast { position: fixed; z-index: 3; left: 50%; bottom: 25px; transform: translate(-50%, 12px); padding: 12px 17px; border: 1px solid #ffffff28; border-radius: 12px; background: #24271f; color: #f4f1e8; opacity: 0; pointer-events: none; transition: .2s ease; font-size: 14px; }
            .toast.show { opacity: 1; transform: translate(-50%, 0); }
            @media (max-width: 760px) {
                .shell { width: min(100% - 32px, 520px); }
                header { height: 68px; }
                .top-note { font-size: 11px; }
                main { min-height: auto; grid-template-columns: 1fr; gap: 32px; padding: 53px 0 34px; }
                h1 { max-width: 450px; font-size: clamp(54px, 14vw, 76px); }
                .intro { font-size: 16px; }
                .visual { min-height: min(90vw, 390px); border-radius: 23px; }
                .button { flex: 1; }
            }
            @media (prefers-reduced-motion: reduce) { *, *::before, *::after { scroll-behavior: auto !important; transition-duration: .01ms !important; } }
        </style>
    </head>
    <body>
        <div class="shell">
            <header>
                <div class="brand"><span class="spark" aria-hidden="true">✳</span> chispa</div>
                <div class="top-note">Un espacio para explorar</div>
            </header>
            <main>
                <section aria-labelledby="title">
                    <div class="eyebrow"><span class="pulse"></span> Ideas en movimiento</div>
                    <h1 id="title">Todo empieza<br>con una <span>chispa.</span></h1>
                    <p class="intro">Un pequeño espacio interactivo para jugar con luz, movimiento y color. Toca el lienzo y mira cómo responde.</p>
                    <div class="actions">
                        <button class="button primary" id="sparkButton" type="button">Encender la chispa <span aria-hidden="true">↗</span></button>
                        <button class="button" id="resetButton" type="button">Empezar de nuevo</button>
                    </div>
                </section>
                <section class="visual" id="visual" aria-label="Visualización interactiva de luz">
                    <canvas id="scene" aria-label="Campo de partículas luminosas. Toca para crear ondas." role="img"></canvas>
                    <div class="hint"><i></i><span id="renderMode">Gráficos en tiempo real</span></div>
                    <div class="visual-label"><b>Un gesto.</b> Nuevas posibilidades.</div>
                </section>
            </main>
        </div>
        <div class="toast" id="toast" role="status" aria-live="polite"></div>
        <script>
            (() => {
                const canvas = document.getElementById("scene");
                const context = canvas.getContext("webgl", { alpha: true, antialias: false, powerPreference: "low-power" });
                const toast = document.getElementById("toast");
                const modeLabel = document.getElementById("renderMode");
                let points = [];
                let animationFrame = 0;
                let toastTimer = 0;
                let gl;
                let program;
                let buffer;
                let positionLocation;
                let timeLocation;
                let resolutionLocation;
                let pointerLocation;
                let startTime = performance.now();
                let pointer = [-10, -10];
                let reducedMotion = matchMedia("(prefers-reduced-motion: reduce)").matches;

                function showToast(message) {
                    toast.textContent = message;
                    toast.classList.add("show");
                    clearTimeout(toastTimer);
                    toastTimer = setTimeout(() => toast.classList.remove("show"), 2100);
                }

                function resize() {
                    const bounds = canvas.getBoundingClientRect();
                    const ratio = Math.min(window.devicePixelRatio || 1, 1.5);
                    const width = Math.max(1, Math.round(bounds.width * ratio));
                    const height = Math.max(1, Math.round(bounds.height * ratio));
                    if (canvas.width !== width || canvas.height !== height) {
                        canvas.width = width;
                        canvas.height = height;
                        if (gl) gl.viewport(0, 0, width, height);
                        if (context) drawFallback();
                    }
                }

                function drawFallback() {
                    if (!context) return;
                    context.clearRect(0, 0, canvas.width, canvas.height);
                    for (const point of points) {
                        const age = (performance.now() - point.time) / 1800;
                        if (age >= 1) continue;
                        const radius = 5 + age * 110;
                        const gradient = context.createRadialGradient(point.x * canvas.width, point.y * canvas.height, 1, point.x * canvas.width, point.y * canvas.height, radius);
                        gradient.addColorStop(0, "rgba(212,243,106," + (1 - age) * .7 + ")");
                        gradient.addColorStop(1, "rgba(212,243,106,0)");
                        context.fillStyle = gradient;
                        context.fillRect(0, 0, canvas.width, canvas.height);
                    }
                    if (!reducedMotion && points.some(point => performance.now() - point.time < 1800)) {
                        animationFrame = requestAnimationFrame(drawFallback);
                    }
                }

                function initializeWebGL() {
                    if (!context) {
                        modeLabel.textContent = "Visualización adaptable";
                        return;
                    }
                    gl = context;
                    const vertexSource = `attribute vec2 position;
                        varying vec2 uv;
                        void main() { uv = position * 0.5 + 0.5; gl_Position = vec4(position, 0.0, 1.0); }`;
                    const fragmentSource = `precision mediump float;
                        varying vec2 uv;
                        uniform vec2 resolution;
                        uniform float time;
                        uniform vec2 pointer;
                        void main() {
                            vec2 p = (uv - 0.5) * vec2(resolution.x / resolution.y, 1.0);
                            float t = time * 0.00035;
                            float d = length(p);
                            float waves = sin(d * 20.0 - t * 4.0) * 0.5 + 0.5;
                            float ring = exp(-abs(d - (0.2 + 0.08 * sin(t))) * 32.0);
                            vec3 green = vec3(0.72, 0.91, 0.34);
                            vec3 warm = vec3(0.96, 0.54, 0.27);
                            float glow = exp(-d * 5.0) * (0.10 + 0.10 * waves) + ring * 0.08;
                            float pointerGlow = exp(-length(p - pointer) * 8.0) * 0.32;
                            float grain = fract(sin(dot(gl_FragCoord.xy, vec2(12.9898, 78.233))) * 43758.5453);
                            vec3 color = mix(green, warm, 0.5 + 0.5 * sin(t * 0.7));
                            gl_FragColor = vec4(color * (glow + pointerGlow) + vec3(0.012, 0.015, 0.011) + grain * 0.008, 1.0);
                        }`;
                    function compile(type, source) {
                        const shader = gl.createShader(type);
                        gl.shaderSource(shader, source);
                        gl.compileShader(shader);
                        if (!gl.getShaderParameter(shader, gl.COMPILE_STATUS)) {
                            gl.deleteShader(shader);
                            return null;
                        }
                        return shader;
                    }
                    const vertex = compile(gl.VERTEX_SHADER, vertexSource);
                    const fragment = compile(gl.FRAGMENT_SHADER, fragmentSource);
                    if (!vertex || !fragment) {
                        modeLabel.textContent = "Visualización adaptable";
                        gl = null;
                        return;
                    }
                    program = gl.createProgram();
                    gl.attachShader(program, vertex);
                    gl.attachShader(program, fragment);
                    gl.linkProgram(program);
                    if (!gl.getProgramParameter(program, gl.LINK_STATUS)) {
                        modeLabel.textContent = "Visualización adaptable";
                        gl = null;
                        return;
                    }
                    buffer = gl.createBuffer();
                    gl.bindBuffer(gl.ARRAY_BUFFER, buffer);
                    gl.bufferData(gl.ARRAY_BUFFER, new Float32Array([-1,-1, 1,-1, -1,1, -1,1, 1,-1, 1,1]), gl.STATIC_DRAW);
                    gl.useProgram(program);
                    positionLocation = gl.getAttribLocation(program, "position");
                    timeLocation = gl.getUniformLocation(program, "time");
                    resolutionLocation = gl.getUniformLocation(program, "resolution");
                    pointerLocation = gl.getUniformLocation(program, "pointer");
                    gl.enableVertexAttribArray(positionLocation);
                    gl.vertexAttribPointer(positionLocation, 2, gl.FLOAT, false, 0, 0);
                    modeLabel.textContent = "WebGL · en tiempo real";
                    animate();
                }

                function animate() {
                    if (!gl || !program) return;
                    gl.useProgram(program);
                    gl.uniform1f(timeLocation, reducedMotion ? 0 : performance.now() - startTime);
                    gl.uniform2f(resolutionLocation, canvas.width, canvas.height);
                    gl.uniform2f(pointerLocation, pointer[0], pointer[1]);
                    gl.drawArrays(gl.TRIANGLES, 0, 6);
                    if (!reducedMotion) animationFrame = requestAnimationFrame(animate);
                }

                function interact(event) {
                    const bounds = canvas.getBoundingClientRect();
                    pointer = [
                        ((event.clientX - bounds.left) / bounds.width - .5) * (bounds.width / bounds.height),
                        -((event.clientY - bounds.top) / bounds.height - .5)
                    ];
                    points.push({ x: (event.clientX - bounds.left) / bounds.width, y: (event.clientY - bounds.top) / bounds.height, time: performance.now() });
                    points = points.slice(-8);
                    if (gl) {
                        if (!reducedMotion) {
                            cancelAnimationFrame(animationFrame);
                            animate();
                        } else {
                            animate();
                        }
                    } else {
                        cancelAnimationFrame(animationFrame);
                        drawFallback();
                    }
                }

                canvas.addEventListener("pointerdown", interact, { passive: true });
                canvas.addEventListener("pointermove", event => {
                    if (event.buttons) interact(event);
                }, { passive: true });
                window.addEventListener("resize", () => { resize(); if (gl && reducedMotion) animate(); }, { passive: true });
                document.addEventListener("visibilitychange", () => {
                    if (document.hidden) cancelAnimationFrame(animationFrame);
                    else if (gl && !reducedMotion) animate();
                });
                document.getElementById("sparkButton").addEventListener("click", () => {
                    const bounds = canvas.getBoundingClientRect();
                    interact({ clientX: bounds.left + bounds.width * (.34 + Math.random() * .32), clientY: bounds.top + bounds.height * (.35 + Math.random() * .3) });
                    showToast("Una nueva chispa está en movimiento");
                });
                document.getElementById("resetButton").addEventListener("click", () => {
                    points = [];
                    pointer = [-10, -10];
                    if (gl) animate();
                    else drawFallback();
                    showToast("La escena está lista para empezar");
                });
                resize();
                initializeWebGL();
            })();
        </script>
    </body>
    </html>
""".trimIndent()
