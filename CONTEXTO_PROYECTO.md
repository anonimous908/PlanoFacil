# PlanoFácil (Ztrene) — Documento Maestro de Producto, Propuesta de Valor e Informe de Mercado (2025–2026)

> **Propósito:** Transferir el contexto completo de **qué se planea construir, por qué se construye así y toda la evidencia de mercado, validación y pruebas de competencia** para continuar el desarrollo con cualquier IA sin perder profundidad estratégica ni decisiones de producto.
> **Identidad:** **PlanoFácil** · Marca/Estudio: **Ztrene** · Paquete Android: `com.ztrene.planofacil` · Plataforma: **Android nativo (`minSdk = 29` / Android 10+)**.

---

## 1. Propuesta de Valor Completa

### El problema real que resolvemos
Hoy en Android existen dos extremos rotos para cualquiera que necesite medir un espacio y diseñar cómo acomodar muebles o construir una casa:
1. **Las apps masivas de diseño (12M–55M de descargas)** —*Planner 5D, magicplan, Home Planner AI, Homestyler, HomeByMe*— abandonaron la simplicidad para perseguir motores 3D pesados (`155–271 MB`), inteligencia artificial generativa, escaneo LiDAR (que solo funciona bien en iPhone Pro), login obligatorio, dependencia de la nube y suscripciones agresivas (`$59` a `$900 USD/año` o `$300–$400 USD/mes`). En un teléfono Android de gama media en obra o en casa, cargan lento, fallan sin internet, tienen errores de medición AR de hasta **15 cm** y bloquean funciones básicas (incluso redimensionar un mueble o exportar un PDF desde el celular).
2. **Las utilidades técnicas ligeras** —*Floor Plan Creator, Moblo, CutList Optimizer, Cortecloud*— funcionan como **islas desconectadas**: unas dibujan cuartos sin muebles modernos ni lógica de apertura, otras modelan un mueble aislado sin los muros del cuarto, y otras optimizan cortes de melamina sin validar si el mueble realmente cabe ni entregar un plano comprensible para el cliente.

### La promesa de PlanoFácil
**PlanoFácil** es la herramienta Android **2D offline-first, ligera (`<20 MB`), sin anuncios y sin cuenta obligatoria** que cierra la brecha exacta que ninguna de las 21 apps líderes en Google Play cubre hoy en un solo flujo móvil:

> **Levantar medidas exactas en 2D en segundos (tecleando las medidas reales del flexómetro o láser) + verificar automáticamente en vivo que ninguna puerta, cajón o electrodoméstico choque y que haya paso libre cómodo + exportar en 1 toque y sin internet un PDF acotado con membrete listo para enviar por WhatsApp.**

### Los 5 pilares diferenciadores
1. **Precisión de flexómetro, no trucos de cámara AR:** entrada numérica directa sin pelear contra el pulgar en pantallas de 6", bloqueo automático a `90°` (opcional para muros reales descuadrados), lupa de precisión por encima del dedo, soporte nativo de `cm / m / mm / pulgadas` y soporte multi-planta (ej. *Casa de 2 pisos*).
2. **Verificador Automático de Holguras y Colisiones ("Semáforo de Obra" en tiempo real):** el diferenciador #1 sin competencia móvil directa. Cada puerta (de cuarto, gabinete, clóset o refrigerador) proyecta su arco real de abatimiento (`90°`, `110°` o `Corrediza`) y cada cajón/horno proyecta su zona de extracción frontal. Al mover o redimensionar un módulo, la app resalta instantáneamente en **rojo** cualquier interferencia y en **verde** los pasos libres ergonómicos (`≥80 cm` óptimo, `60–79 cm` justo, `<60 cm` bloqueado; `90–100 cm` frente a cocinas e islas, `70 cm` frente a clósets). Funciona como un **seguro contra errores costosos de fabricación o compra**.
3. **Flujo real de cierre por WhatsApp (100% offline):** generación nativa de PDF dentro del teléfono (`PdfDocument`, cero nube AWS, cero esperas de 20 minutos en web) con logotipo/membrete del taller y **PDF Doble Vista** (*Vista Cliente* limpia y entendible + *Vista Taller* con cotas técnicas), listo para compartir por WhatsApp en menos de 1 minuto incluso en un sótano u obra gris sin señal.
4. **Claridad visual sin peso 3D:** vista principal en **Planta 2D** nítida, complementada con **Alzado 2D frontal** (para ver alturas de alacenas, campana, tarja y cajones) y una **Vista 3D isométrica ligera (2.5D en Canvas puro)** sin OpenGL, sin Unity y sin ARCore, manteniendo el APK debajo de 20 MB y fluido en cualquier Android 10+.
5. **Privacidad radical y precio honesto de pago único:** cero anuncios, cero trackers SDK, cero permisos invasivos (no pide cámara, micrófono ni GPS) y monetización transparente sin rentas abusivas (`Gratis $0` / `Pro para siempre $150 MXN` pago único).

### Público objetivo (dual y complementario)
- **Perfil A — Prosumer (Carpinteros e instaladores independientes de cocinas y clósets de melamina en LATAM + EE. UU.):** miden de pie en casa del cliente con cinta o láser, trabajan en teléfonos Android de gama media, muchas veces sin señal estable, y cierran el anticipo mandando la propuesta por WhatsApp el mismo día.
- **Perfil B — Remodeladores y autoconstructores B2C:** personas que van a amueblar una recámara, remodelar una cocina o planear una casa de 2 pisos y necesitan verificar con medidas exactas qué cabe antes de gastar dinero o levantar un muro.

---

## 2. Qué se planea construir (Alcance Funcional por Fases)

### Fase v1.0 — MVP Publicable en Google Play (Limpio, Rápido y Monetizable)
1. **Arranque instantáneo sin fricción:**
   - Sin login, sin crear cuenta, sin onboarding de 10 pantallas.
   - Una sola tarjeta de bienvenida limpia: *"Bienvenido a PlanoFácil"* · *"Dibuja, crea y guarda todo sin internet"* · botón único *"Vamos a ello"*.
2. **Home principal con barra inferior de 3 pestañas:**
   - **Proyectos:** lista limpia de proyectos guardados localmente con miniaturas CAD reales (ej. *Recámara*, *Cocina*, *Casa de 2 pisos*) y botón flotante `+ Nuevo plano` que entra directo al lienzo (sin formularios intermedios).
   - **Plantillas:** diseños base listos para no partir de una hoja en blanco (*Cocina en L*, *Cocina lineal*, *Recámara 3×3*, *Clóset vestidor*, *Baño completo*, *Casa 2 pisos*) con filtros por categoría.
   - **Ajustes:** configuración de membrete/logo del taller para el PDF, espesor de melamina por defecto (`15 mm` / `18 mm`), unidad preferida (`cm / m / mm / in`), bloqueo a `90°`, estado del plan Pro y respaldo local `.json`.
3. **Editor 2D interactivo (`Planta 2D`):**
   - Dibujo y edición de muros con snap a `90°`, cotas dinámicas editables por teclado numérico, zoom/pan fluido, selector de pisos (`Piso 1`, `Piso 2`), `Undo / Redo` ilimitados, lupa sobre el pulgar y botón centrar.
   - Catálogo modular por categorías (`Cocina`, `Construcción`, `Recámara`, `Baño`, `Libre` / caja genérica etiquetable).
   - Hoja inferior de edición de módulo: `Ancho / Fondo / Alto` exactos, tipo de apertura (`90°`, `110°`, `Corrediza`) y acciones (`Girar`, `Giro puerta`, `Duplicar`).
   - Motor geométrico en tiempo real para arcos de puertas, detección de choques (rojo) y medición de paso libre (verde).
4. **Exportación local a WhatsApp + Persistencia + Cobro:**
   - Base de datos local **Room** (autoguardado silencioso).
   - Generador de imagen PNG (gratis con marca de agua discreta) y **PDF nativo offline** (`android.graphics.pdf.PdfDocument`) limpio con membrete (Pro) + compartir directo a WhatsApp vía `FileProvider`.
   - **Google Play Billing** para desbloqueo único vitalicio (`$150 MXN`).

### Fase v1.1 — Diferenciación Profesional
- **Alzado 2D frontal dinámico:** generado desde los módulos colocados en planta, mostrando alturas de gabinetes superiores, campana, estufa, tarja y cajoneras con cotas verticales y horizontales.
- **Vista 3D isométrica ligera (2.5D en Jetpack Compose `Canvas`):** proyección matemática ligera con rotación de ángulos para que el cliente entienda el volumen sin inflar el APK ni trabar teléfonos modestos.
- **Descuento automático de espesor de melamina (`15 mm` / `18 mm`)** aplicado a módulos de carpintería.
- **PDF Doble Vista:** selector entre **Vista Cliente** (limpia y visual) y **Vista Taller** (con todas las cotas técnicas).
- **Respaldo y restauración local `.json`** (para guardar copia en el celular o Google Drive sin depender de servidores propios).

### Qué NO se va a construir (exclusiones estratégicas)
- **NO motor 3D fotorrealista (OpenGL/Filament/Unity) ni escaneo ARCore/LiDAR:** destruye el peso del APK, exige gama alta y produce errores de hasta 15 cm en obra.
- **NO suscripciones recurrentes:** alta fricción en Android LATAM y fuerte rechazo en reseñas de Play Store.
- **NO cotizador de precios en dinero dentro de la app:** en México los precios de melamina, herrajes y mano de obra cambian constantemente por proveedor/cliente y cotizar dentro del plano no encaja en el flujo real del taller.
- **NO anuncios publicitarios ni trackers SDK:** los anuncios destruyen el rating (`3.7★–4.2★`) y arruinan la credibilidad frente a un cliente en obra.
- **NO textos de relleno ni alertas invasivas en pantallas de listado:** sin etiquetas de *"100% Offline"* en el header, sin contadores de *"X planos guardados en este teléfono"*, sin badges de choque/OK en la lista de proyectos y sin reglas de negocio en la pantalla de bienvenida.

---

## 3. Estrategia de Monetización y Aprendizajes de Validación (7 Iteraciones)

Antes de definir el producto final se ejecutaron **7 iteraciones aisladas** de validación cuantitativa (`idea-validator`) evaluando distintos enfoques de verticales y precios:

| Iter. | Configuración evaluada | Score Estándar | Score Puro | Monetiz. | Distr. | Riesgo Play | Veredicto |
|:---:|---|---:|---:|---:|---:|---:|---|
| **1** | Plano 2D genérico (`$14.99/año` · `$29.99` único) | 46/100 | 48/100 | 40 | 34 | **82** | ITERAR |
| **2** | Holguras + PDF membretado + Pase `$5.99` / Pro `$19.99/año` | 53/100 | 55/100 | 58 | 37 | 78 | ITERAR |
| **3** | + 1 PNG nítido gratis + `$19.99` vitalicio + CSV CutList | 46/100 | 48/100 | 45 | 35 | 68 | ITERAR |
| **4A** | **Vertical Melamina/Cocinas (Planta+Alzado + tarifas + `$499 MXN` / `$39.99/año`)** *(récord)* | **56/100** | **58/100** | **62** | **44** | 74 | ITERAR |
| **4B** | Contratistas + Fotos CameraX + Firma en Obra (`$599 MXN` / `$49.99/año`) | 49/100 | 52/100 | 58 | 36 | 66 | ITERAR |
| **4C** | Mismo 4A con suscripción barata México (`$20 MXN/mes` · `$200 MXN/año`) | 42/100 | 44/100 | 28 | 26 | 72 | **NO-GO** |
| **5** | 4A + Snap 90° opcional + Pase OXXO 30d + QR Centros de Corte | 47/100 | 50/100 | 50 | 34 | 45 | ITERAR |

### Lecciones decisivas de la validación y decisión final de precio
- **Techo en papel:** `56/100` estándar (`58/100` puro). Sin usuarios reales ni métricas de campo, ninguna iteración teórica pasa de ~58/100; el siguiente salto real viene de lanzar y validar en campo.
- **Por qué murió la suscripción barata (`$20 MXN/mes`, Iter. 4C):** en México, descontando **16% de IVA + 15% de comisión de Google Play**, solo quedan `$14.66 MXN/mes`, destruyendo el margen neto sin mejorar la conversión frente a opciones gratis.
- **Decisión final del fundador (simple, honesta y alineada al mercado real de Google Play):**
  - **Gratis (`$0`):** dibujo 2D ilimitado, holguras, plantillas, 0 anuncios, 100% offline, PNG con marca de agua ligera.
  - **Pro para siempre (`$150 MXN` pago único, ~`$7.50 USD`):** PDF limpio para WhatsApp, membrete/logo, PDF Doble Vista, Alzado 2D, Vista 3D ligera, proyectos ilimitados y respaldo `.json`.
  - Este precio se alinea directamente con los dos modelos mejor valorados por carpinteros y usuarios Android: *Floor Plan Creator* (`$4.99–$7.99 USD` pago único) y *Moblo* (`$7.99 USD` pago único).

---

## 4. Hallazgos de Pruebas en Vivo (10 Apps Competidoras en Moto G75)

Además de la auditoría documental, se instalaron y probaron en mano (incluyendo pruebas de arranque en frío tras borrar caché/datos) las 10 apps competidoras principales en un Moto G75:
- **Floor Plan Creator (Referente #1 en UX — 9.5/10):** entorno limpio, sin saturación, rápido y entendible desde el primer segundo. Sus únicas 2 debilidades claras: **tiene anuncios** en gratis y **su modo 3D / visualización rápida no es fluida ni amigable**.
- **Planner 5D:** buena animación inicial, pero **exige cuenta de Google al entrar**, tiene un **onboarding eterno de 10+ pantallas** que desespera, cobra suscripción alta (~`$400 MXN+/año` o más según región), no ofrece demo guiado rápido y **satura visualmente** la pantalla frente a Floor Plan Creator.
- **Moblo:** excelente limpieza del espacio de trabajo con base/suelo visible que orienta al usuario al instante, pero limitado a un solo mueble aislado y sin cuarto/holguras.
- **Home Design 3D:** único que mostró un switch `2D | 3D` útil (idea adoptada en PlanoFácil como `Planta 2D | Alzado 2D | Vista 3D`), pero **muy difícil de maniobrar** en pantalla táctil.
- **Bosch MeasureOn:** no supera en nada a Floor Plan Creator y sufre errores táctiles graves (al editar una pared pierde los 90° y el dedo tapa la medida).
- **Home Planner AI:** suscripción agresiva (~`$20/semana` o bloques semestrales forzosos en Android) → abandono inmediato.
- **Apps con registro forzado sin Google / ubicación obligatoria / interfaz tipo Excel:** muerte instantánea en el primer minuto.

---

## 5. Informe Completo de Auditoría de Mercado en Google Play (2025–2026)

### 5.1 Tabla maestra de las 21 apps activas auditadas en Google Play

| # | App (Android) | Descargas y Rating (2025–2026) | Modelo y Precio Real (USD) | Qué incluye GRATIS | Qué cobra en PRO | Falla #1 o Queja Principal Verificada (2025–2026) |
|:-:|:---|:---|:---|:---|:---|:---|
| 1 | **Planner 5D: AI Home Design** (`com.planner5d.planner5d`) | 55M AppBrain (50M+ Play) · `4.47★` (548K–608K) | Freemium + Suscripción (`$19.99/mes` o `$59.99/año`; Pro `$49.99/mes`) | Proyectos 2D/3D, ~mitad catálogo, sin renders HD | Catálogo completo (8,400–10,000+ objetos), renders HD, IA, lectura de planos | Pop-ups constantes de cobro, **bloqueo de redimensionar muebles tras paywall**, PDF roto en móvil (solo web, tarda 20 min) y 9 SDKs de rastreo |
| 2 | **Home Planner AI** (ex Room Planner, `com.icandesignapp.all`) | 35M AppBrain · `4.0★` (221K) | Freemium + Suscripción auto-renovable (bloques semestrales en Android) | Hasta 10 diseños, catálogo limitado, regla básica | 400K+ ítems, renders 4K, 360°, Room Scan, PDF lista de compras | Suscripción rígida (solo bloques de 6 meses reportados en Android) y Room Scan PRO engañoso en Samsung (no escanea muebles) |
| 3 | **Home Design 3D** (`fr.anuman.HomeDesign3D`) | 25M AppBrain (10M+ Play) · `4.15★` (40.9K) | Freemium con anuncios + Suscripción Premium | Diseño 2D/3D con anuncios y límites de pisos | Pisos ilimitados, guardado multiplataforma, biblioteca completa | Pérdida de diseños sin guardar tras pagar, actualización sep 2026 rompió el modo offline (exige internet al abrir) y botones recortados |
| 4 | **AR Plan 3D Tape Measure** (`com.grymala.arplan`) | 18M AppBrain · `4.31★` (225.5K) | Freemium con anuncios + Suscripción | Medición AR básica de perímetro y altura con anuncios | Escaneo automático, PDF/DXF/OBJ, cálculo costos, sin anuncios | Autoscan limitado a pocos modelos Android específicos y saturación de pantallas de suscripción |
| 5 | **magicplan** (`com.sensopia.magicplan`) | 13M AppBrain · `4.3★–4.4★` (128K) | Prueba 2 proyectos + Suscripción (App Store `$129.99–$899.99/año`; Web PRO `$250–$400/mes`) | 2 proyectos de prueba con dibujo, AR y vista 3D | Proyectos por volumen, reportes PDF, presupuestos, AWS nube, Xactimate | Precios prohibitivos (`$30–$40/proyecto`, penalización 50% por cancelar), errores AR de hasta 15 cm en Android, exporta solo en nube AWS y sin botón Rehacer |
| 6 | **Homestyler** (`com.autodesk.homestyler`) | 12M AppBrain (10M+ Play) · `3.25★` (72.2K) | Freemium + Suscripción (`$4.90–$19.60/mes`) + monedas | Planificador 3D en nube, renders 1K con marca de agua | Renders 2K/4K sin marca, planos a color, BOM, créditos IA | Baja calificación Android (`3.25★`), carga muy lenta en teléfonos modestos o internet lento y 30 permisos solicitados |
| 7 | **Floor Plan Creator** (`pl.planmieszkania.android`) | 10M+ Play (43M AppBrain) · `3.9★` global (`4.5★` LATAM) | Freemium con anuncios + Pago único (`$4.99–$7.99 USD` Android) / Play Pass | Dibujo 2D exacto, cotas, áreas, láser Bluetooth, S-Pen | Exportación PNG/PDF/DXF/SVG/CSV, impresión a escala, nube, sin anuncios | **Bloqueo total de exportación en gratis** (ni PNG con marca de agua), catálogo de muebles pobre (obliga a usar cajas genéricas) y sin lógica de carpintería/colisiones |
| 8 | **HomeByMe** (`com.threeds.homebyme`) | 4.7M AppBrain (1M+ Play) · `4.05★` (24.5K) | Freemium sin anuncios + Suscripción (`$29/mes` o `$299/año`) | 2 proyectos gratis, vista 2D/3D y visualización offline | Proyectos extra, renders HD/4K, AutoDesign IA | Congelamientos repetidos (~10 veces en 30 min) sin autoguardado; borrar un proyecto gratis no devuelve el cupo de 2 |
| 9 | **Polycam** (`ai.polycam`) | 4.1M AppBrain (1M+ Play) · `3.31★` (24.2K) | Freemium sin anuncios + Suscripción Pro | Fotogrametría por fotos (Modo Objeto), recorte/escala | Mallas `.obj/.stl/.fbx`, nubes de puntos `.dxf/.las`, planos | Sin paridad con iOS (carece de Space Mode LiDAR), excluye GPUs modestas y exige `≥3.5 GB RAM` |
| 10 | **Mi Cocina: Planificador 3D** (`com.kitchensketches`) | 4.0M AppBrain (1M+ Play) · `4.3★–4.4★` (4.7K+) | Prueba `1 + 3 días` con tarjeta → Suscripción PRO | Armar cocinas con módulos predefinidos, captura 3D PNG/JPG | Edición/personalización de módulos y catálogo extendido | **No ofrece centímetros** (solo mm y pulgadas), sin plano 2D acotado ni PDF, edición de módulos bloqueada tras muro de pago de 24h |
| 11 | **Home Design 3D Outdoor** (`fr.anuman.HomeDesign3DOutdoorGarden`) | 3.7M AppBrain · `2.30★` (32.9K) | Freemium con anuncios + Pago/Suscripción | Exploración mínima con anuncios | Crear y guardar proyectos nuevos | Paywall bloqueante al nombrar el primer proyecto y acoso constante por upgrade |
| 12 | **Moblo - 3D Furniture Design** (`fr.moblo`) | 2.6M AppBrain (1M+ Play) · `4.0★` Play (6.9K) | Freemium sin anuncios + **Pago único `$7.99 USD`** | Modelado 3D de 1 mueble (máx. 12 piezas), lista de piezas | Proyectos/piezas ilimitadas, 180+ materiales, `.csv`, `.stl/.obj`, PDF del mueble | **Solo modela 1 mueble aislado** (no dibuja la habitación, muros ni pasillos), faltan cortes diagonales y espesor de tablero predefinido |
| 13 | **MeasureOn (Bosch Global)** (`com.bosch.ptmt.measrOn`) | 1.5M AppBrain (1M+ Play) · `5.0★` AppBrain (quejas recientes) | Freemium sin anuncios + Suscripción nube/exportación | Dibujo con dedo o láser Bosch GLM, fotos/notas | Exportación sin marca de agua (imagen, DXF/DWG), nube | Cobra suscripción para exportar incluso una imagen limpia tras comprar un láser caro; límite de 1 puerta por cuarto en gratis |
| 14 | **Live Home 3D** (`com.belightsoft.livehome3d`) | 1.2M AppBrain (1M+ Play) · `4.01★` (1.8K) | Freemium + Suscripción (`$24.99/año`) o Pro `$129.99` único | Hasta 2 pisos, dibujo 2D/3D, exportación con marca | Pisos ilimitados, elevaciones, sin marca de agua | Exige Android 12+ y `≥4 GB RAM`, uniones 2D inestables al mover muros y sin conteo de materiales |
| 15 | **CutList Optimizer** (`com.cutlistoptimizer`) | 1M+ Play · `4.4★` | Freemium con anuncios + Suscripción o pase web `$4.90`/3 días | 5 cálculos/día, 5 proyectos, veta, kerf, tapacantos, PDF | Cálculos/proyectos ilimitados, sin anuncios | No dibuja planos de cuartos ni muebles; fallo grave cobrando suscripciones pausadas sin desbloquear la app |
| 16 | **Sweet Home 3D Mobile** (`com.eteks.sweethome3d.mobile`) | 870K AppBrain · `3.38★` (2.4K) | Freemium en Android (escritorio es gratis) | Trazado sobre plano importado, 2D/3D básico | Exportaciones y funciones móviles extendidas | Rating bajo en Android (`3.38★`) y modelado de techos errático frente a la versión de PC |
| 17 | **Cortecloud** (`br.com.cortecloud.app`) | 680K AppBrain (500K+ Play) · `3.21★` (803) | Gratis B2B2C (financiado por centrales de corte afiliadas) | Cotización con tienda, plano de corte, vista 3D rayos X | Depende de vincularse a una central de corte activa | Imposible cotizar o agregar tableros sin vincularse primero a una tienda afiliada; fallos de clasificación de cuenta |
| 18 | **CamToPlan** (`com.tasmanic.camtoplan`) | 380K AppBrain (`#3 Top Paid Business` en México) · `4.43★` (7.9K) | **Pago único directo `$19.99 USD`** | Sin versión gratuita en esta ficha | Medición AR, plano rápido, áreas, PNG/DXF | Desvío severo en ARCore (~3 pies de error en muro de 6 pies al inclinar cámara) y falla en pisos lisos/reflejantes |
| 19 | **CubiCasa** | 100K+ AppBrain · `3.5★` | Freemium por escaneo remoto | Plano 2D LITE generado desde cámara | Planos 2D completos y 3D procesados remotamente | No permite dibujar a mano ni editar libremente; dependencia total de internet/procesamiento remoto |
| 20 | **Bosch MeasureOn (EE. UU.)** (`com.bosch.ptmt.na.measrOn`) | 83K AppBrain · `3.51★` (638) | Freemium + Suscripción anual para guardar/imprimir | 1 proyecto / 3 espacios con dedo o láser Bosch | Guardado/impresión sin restricciones y nube | UX pensada para mouse: editar un muro altera los 90° y el valor queda tapado bajo el pulgar; bloqueos frente a clientes |
| 21 | **Cutlist Optimizer (LoopLab)** (`com.antinucleus.cutlistoptimizer`) | 13K AppBrain (lanzada jun 2026) · Reseñas `2★` | Freemium con anuncios + IAP | Optimización de cortes con anuncios | Sin anuncios y funciones ampliadas | Usuarios en EE. UU. no encuentran dónde cambiar de métrico a pulgadas estándar |

*(Referentes excluidos de las 21 activas: **SketchUp Viewer** fue retirada de Google Play en agosto 2025 tras caer a `2.06★` y dejar de abrir archivos 2024–2025; **RoomSketcher** se enfoca en escritorio/tablets a `$144/año`; **ArcSite** no tiene plan gratis y cobra `$10–$14.99/mes`.)*

---

### 5.2 Comparativa de los 2 segmentos de usuario

| Dimensión | Remodelador / Autoconstructor B2C | Prosumer: Carpintero / Instalador de Melamina (LATAM + EE. UU.) |
| :--- | :--- | :--- |
| **Frecuencia de uso** | Episódica (1 a 3 proyectos en semanas puntuales) | Recurrente (múltiples levantamientos y entregas cada semana) |
| **¿Le basta 2D limpio o exige 3D?** | Acepta 2D limpio para distribución y medidas (ver qué cabe); exige 3D solo si busca decoración/estilos | Prioriza **2D acotado y rápido en obra**; una vista 3D ligera o alzado ayuda a explicar al cliente si no frena la medición |
| **Flujo actual dominante** | Prueba Planner 5D / Home Planner → abandona por paywall → pasa a Floor Plan Creator o papel | Papel y lápiz con cinta/láser → *CutList Optimizer* o *Cortecloud* en taller → texto o foto de croquis por WhatsApp |
| **Mayor frustración hoy** | Suscripciones mensuales/semestrales imposibles de justificar para 1 solo proyecto + lag 3D | Apps pesadas sin internet real en obra, errores AR de 15 cm y falta de un plano limpio con holguras para mandar por WhatsApp |
| **Qué hace que pague `$150 MXN` único** | Evitar equivocarse comprando muebles/cocina que no caben y compartir el plano limpio con su familia o maestro | Verse profesional frente al cliente en 1 minuto por WhatsApp, evitar errores de puerta/cajón que cuestan miles de pesos y no pagar renta mensual |

---

### 5.3 Los 5 ejes críticos del informe competitivo (Competidores Directos)

1. **Gap de Colisiones y Holguras (*Clash Detection*):**
   - Ni *Floor Plan Creator*, ni *magicplan*, ni *Planner 5D*, ni *Moblo*, ni *Mi Cocina 3D* tienen detección automática de choques en planta 2D. A lo mucho dibujan un arco estático pasivo que no avisa nada.
   - En 2026, herramientas web como **ArchiDesk** (`boizar.com`, con indicador *"Todo cabe"* verificando `70 cm` frente a clósets, `100 cm` frente a cocinas/islas, `90 cm` frente a refrigeradores y `60 cm` alrededor de camas), **RoomFit** y **FloorPlanCreator.ai** validan que el mercado busca exactamente esta función — pero **nadie la ofrece en una app Android nativa 2D offline**.
2. **Peso APK, Offline Real y Privacidad:**
   - *Planner 5D* (`238–271 MB`, 9 SDKs de rastreo, 7 categorías de datos compartidos), *magicplan* (`175–203 MB`, 28–29 permisos, 10 sensibles, exportación obligatoria en AWS), *Moblo* (`155.8 MB`, pide cámara AR/GPS).
   - *Floor Plan Creator* (`10.1–16.5 MB`) demuestra que un motor 2D nativo puede ser ultraligero. PlanoFácil apunta a `<20 MB`, **cero cámara/micrófono/GPS**, **cero SDKs de rastreo** y operación **100% local**.
3. **Economía real del carpintero frente a SaaS:**
   - Un clóset de melamina gama media en CDMX ronda `$12,000–$22,000 MXN` instalado. Pagar `$300–$500 USD/mes` en *magicplan* o `$20–$50 USD/mes` en *Planner 5D* es inviable para un taller independiente.
   - En contraste, el pago único bajo (`$4.99–$7.99 USD` / `$150 MXN`) tiene una recepción abrumadoramente positiva en reseñas y Reddit (`r/woodworking`, `r/cabinetry`, `r/floorplan`).
4. **Flujo de WhatsApp y Entregabilidad:**
   - *Planner 5D* no genera PDF en móvil (solo en web, tardando hasta 20 min). *magicplan* requiere internet (AWS) y genera estética corporativa de aseguradora. *Mi Cocina 3D* solo saca capturas 3D sin plano 2D acotado. *Moblo* exporta el mueble suelto sin los muros del cuarto.
   - PlanoFácil resuelve el eslabón completo: **plano 2D acotado del cuarto real + validación visual de que todo abre sin chocar + membrete del taller + envío directo por WhatsApp en <1 minuto sin internet**.
5. **Por qué el minimalismo 2D offline gana en 2026:**
   - En pantallas de 6 pulgadas y teléfonos Android de gama media, manipular 3 ejes en obra frena el trabajo y agota la batería. La geometría 2D exacta con entrada numérica directa + Alzado 2D + Vista 3D isométrica ligera entrega el 100% del valor práctico con el 10% del peso y complejidad.

---

## 6. Arquitectura Técnica Planeada

- **Lenguaje y UI:** Kotlin + Jetpack Compose (`Canvas` nativo para renderizado 2D, Alzado 2D y proyección isométrica 2.5D).
- **Target Android:** `minSdk = 29` (Android 10, cubre >94% de dispositivos activos), `targetSdk = 37`, Edge-to-Edge en Modo Claro.
- **Persistencia local:** Room (SQLite offline) para proyectos, plantas/pisos, muros, módulos y ajustes del taller + serialización `.json` para respaldo local.
- **Motor geométrico 2D (puro Kotlin, testeable unitariamente):** coordenadas en milímetros internos (precisión sin errores de coma flotante), snap a `90°` configurable, cálculo de arcos de abatimiento, intersección de polígonos/arcos para choques y distancia mínima de paso libre.
- **Exportación offline:** `android.graphics.pdf.PdfDocument` + `Canvas` compartido para generar Carta/A4 vectoriales nítidos y compartir vía `FileProvider` directo a WhatsApp.
- **Monetización:** Google Play Billing Library (producto in-app `NON_CONSUMABLE` de pago único `$150 MXN`).
- **Peso objetivo del AAB/APK:** `<20 MB`, sin dependencias nativas pesadas (cero OpenGL, cero ARCore, cero Firebase/SDKs de anuncios).
