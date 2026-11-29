# Ficha de Google Play — Email Alarm

Todo lo que hay que cargar en Play Console, listo para copiar.
Los límites de caracteres son los de Play; `play/verificar_ficha.py` los comprueba.

---

## Novedades de la 1.13 (versionCode 14) — CARGADAS

Archivo firmado y verificado:
`app/build/outputs/bundle/release/email-alarm-1.13-firmado.aab`
(6 tonos, billing, `review-ktx`, versionCode 14 en el manifiesto.)

Lo que entra: el pedido de reseña de Play (`Resenia.kt`) y los remitentes
de ejemplo sin marcas reales. Ninguna de las dos es una función nueva que
la persona pida, así que las notas no prometen nada.

Van en **cuatro** idiomas, no dos: Play pide `en-US`, `es-419`, `es-ES` y
`es-US`, cada uno entre sus etiquetas. Los tres de español llevan el mismo
texto.

**Español** (91/500), para `es-419`, `es-ES` y `es-US`

```
• Ejemplos más claros dentro de la app, sin nombres de empresas reales.
• Mejoras internas.
```

**Inglés** (87/500), para `en-US`

```
• Clearer examples inside the app, with no real company names.
• Internal improvements.
```

---

## Datos generales

| Campo | Valor |
|---|---|
| Categoría | Productividad |
| Etiquetas sugeridas | Alarma, Correo electrónico, Productividad |
| Público objetivo | **18 años o más**: evita entrar en las políticas de Familias, que no aportan nada para esta app |
| Contiene anuncios | No |
| Compras dentro de la app | **Sí**: suscripción mensual (US$1.99) o anual (US$9.99), ambas con 7 días gratis |
| Política de privacidad | `https://email-alarm.vercel.app/privacy/` (fuente: `web/privacy/index.html`) |

---

## Datos de contacto de la ficha

Van en Play Console, en **Crecimiento > Presencia en Play > Ficha principal**, seccion *Datos de contacto*. A diferencia de Apple, Play no tiene un campo "URL de soporte" aparte: lo que se muestra como asistencia de la app es el sitio web de contacto.

| Campo | Valor |
|---|---|
| Correo electronico | support@email-alarm.com |
| Sitio web | `https://www.email-alarm.com/help/android/` |

**Pendiente de cargar a mano (20/11/2026).** El sitio web apuntaba a la pagina de producto. La de ayuda de Android es la que corresponde, y a diferencia de Apple este cambio sale solo, sin esperar a una version nueva.

---

## Ficha en inglés (idioma por defecto)

**Título** (máx. 30):

```
Email Alarm: Urgent Alert
```

**Descripción corta** (máx. 80):

```
An alarm for the emails that matter. Stop waiting - we'll tell you.
```

**Descripción completa** (máx. 4000):

```
Do you ever feel like you're not free?

Like you lose the whole day checking your phone every ten minutes to see if that email finally came.

You can't relax, can't sleep, can't focus on anything else, because if you miss it, it's gone.

That's why Email Alarm exists.

Set an alarm, close your inbox, and get on with your life. When that email lands, your phone rings like an alarm clock: loud, full screen, even on silent.

Until it rings, it's like it isn't there.

▬▬▬ WHO IT'S FOR ▬▬▬

• WORK SHIFTS
  When shifts go first come, first served, the first reply gets it. Every minute counts.

• PAPERWORK AND IMMIGRATION
  You're waiting on immigration, a lawyer or a consulate, and you don't know when it will arrive or from which address.

• SALES AND CLIENTS
  When the deal is on the table, whoever answers first wins.

• ON-CALL AND ALERTS
  System alerts, server warnings or urgent messages from your team.

▬▬▬ HOW IT WORKS ▬▬▬

1. Create an alarm with the sender you're expecting, or a word you know will be in the subject.
2. Get on with your life.
3. When that email arrives, your phone rings like an alarm clock.

Keep as many alarms as you want and turn them on or off anytime. If you set both a sender and a word, it rings when either one matches.

▬▬▬ WHY IT'S DIFFERENT ▬▬▬

✓ Rings even with your phone on silent, and in Do Not Disturb once you allow it
✓ Full screen over the lock screen: it wakes you up
✓ Works with Gmail, Outlook, Samsung Email, Yahoo Mail and more, across all your accounts
✓ Test button: check that it works before you need it
✓ A different sound for each alarm: know which email arrived without looking
✓ Flexible matching: "uscis" also rings for "USCIS Online Account". Capitals and accents don't matter.
✓ Recent activity: see the latest emails it detected and whether it rang
✓ No account, no sign-up, no passwords

▬▬▬ YOUR EMAIL NEVER LEAVES YOUR PHONE ▬▬▬

Email Alarm does NOT connect to your email account. It never asks for your password. It doesn't read your email on any server.

It only reads the notifications your email app already shows, and checks them right there on your phone. Nothing is uploaded. Nothing is shared. No ads, no tracking.

Its only connection is to Google Play, to check your subscription.

▬▬▬ TO MAKE IT WORK ▬▬▬

• Your email app must be installed on this phone with notifications turned on.
• Emails that land in spam don't create a notification, so they can't ring. For new senders, create a Gmail filter with "Never send it to Spam".
• Outlook and some other apps only show the sender's name, not the address. The app accounts for it and warns you when an alarm won't be able to match.

▬▬▬ PRICING ▬▬▬

7 days free. Then US$1.99 per month or US$9.99 per year (or the equivalent in your currency). Cancel during the trial and you pay nothing. Cancel anytime in Google Play.

Stop checking your inbox every two minutes.
```

---

## Ficha en español

### PENDIENTE DE CARGAR: título y descripción corta nuevos (28/11/2026)

**Por qué:** medido el 27/11, en Play en español la app **no aparece** en
"alarma correo importante", ni entre los primeros nueve. Los textos actuales
no contienen **ninguna** de las palabras que la gente escribe: dicen "emails",
y nunca "correo", ni "suena", ni "silencio", ni "despertador". La que sale
primera (Message Alarm) dice "alarma fuerte cuando llega un SMS, chat o correo
importante, incluso en silencio". Play pesa el **título** por encima de todo,
y después la descripción corta.

**Título nuevo** (29 de 30):

```
Email Alarm: Alarma de Correo
```

**Descripción corta nueva** (77 de 80):

```
Suena como un despertador cuando llega un correo importante, aun en silencio.
```

Alternativa más corta, si la de arriba suena forzada (67 de 80):

```
Alarma de correo: suena fuerte aunque el teléfono esté en silencio.
```

Dónde se cargan: Play Console -> la app -> **Grow -> Store presence -> Main
store listing**, selector de idioma en **Español**. Se guarda y hay que
**recargar y releer el valor real**, que esa pantalla ya mintió antes.

### Lo que está cargado hoy

**Título** (máx. 30):

```
Email Alarm: Alerta Urgente
```

**Descripción corta** (máx. 80):

```
Alarma para tus emails importantes. No los esperes más, nosotros te avisamos.
```

**Descripción completa** (máx. 4000):

```
¿A veces sientes que no eres libre?

Que pierdes el día mirando el teléfono cada diez minutos para ver si llegó ese email que tanto esperas.

Que no puedes salir tranquilo, ni dormir tranquilo, ni concentrarte en otra cosa, porque si te lo pierdes, se acabó.

Email Alarm existe para eso.

Configuras una alarma, cierras el correo y sigues con tu vida. Si ese email llega, el teléfono suena como un despertador: fuerte, a pantalla completa, aunque esté en silencio.

Hasta que suene, es como si no existiera.

▬▬▬ PARA QUIÉN ES ▬▬▬

• TURNOS DE TRABAJO
  Si los turnos se asignan por orden de llegada, el que contesta primero se lo lleva. Cada minuto vale.

• TRÁMITES E INMIGRACIÓN
  Esperas respuesta de migraciones, de un abogado o del consulado, y no sabes ni cuándo llega ni de qué dirección viene.

• VENTAS Y CLIENTES
  Cuando el negocio está sobre la mesa, el primero que responde gana.

• GUARDIAS Y AVISOS
  Alertas de sistemas, servidores o mensajes urgentes de tu equipo.

▬▬▬ CÓMO FUNCIONA ▬▬▬

1. Creas una alarma con el remitente que esperas, o con una palabra que sabes que va a estar en el asunto.
2. Sigues con tu vida.
3. Cuando ese email llega, el teléfono suena como un despertador.

Puedes tener todas las alarmas que quieras y encenderlas o apagarlas cuando quieras. Si pones remitente y palabra, suena con cualquiera de los dos.

▬▬▬ POR QUÉ ES DISTINTA ▬▬▬

✓ Suena aunque el teléfono esté en silencio, y también en No Molestar si le das ese permiso
✓ Pantalla completa sobre la pantalla de bloqueo: te despierta
✓ Funciona con Gmail, Outlook, Samsung Email, Yahoo Mail y más, en todas tus cuentas
✓ Botón de prueba: compruebas que funciona antes de necesitarlo
✓ Un sonido distinto para cada alarma: sabes qué email llegó sin mirar el teléfono
✓ Búsqueda flexible: si pones "uscis", también suena con "USCIS Online Account". No importan mayúsculas ni tildes.
✓ Actividad reciente: ves los últimos emails detectados y si sonó o no
✓ Sin cuenta, sin registro, sin contraseñas

▬▬▬ TU EMAIL NUNCA SALE DE TU TELÉFONO ▬▬▬

Email Alarm NO se conecta a tu cuenta de correo. No pide tu contraseña. No lee tus emails en ningún servidor.

Solo lee las notificaciones que tu app de correo ya muestra, y las revisa ahí mismo, en tu teléfono. Nada se sube a internet. Nada se comparte. Sin publicidad, sin rastreo.

Su única conexión es con Google Play, para verificar tu suscripción.

▬▬▬ PARA QUE FUNCIONE ▬▬▬

• Tu app de correo tiene que estar instalada en este teléfono y con las notificaciones activadas.
• Los emails que caen en spam no generan notificación, así que no pueden sonar. Para remitentes nuevos, crea un filtro en Gmail con "Nunca enviarlo a spam".
• Outlook y algunas apps solo muestran el nombre del remitente, no la dirección. La app lo tiene en cuenta y te avisa cuando una alarma no va a poder coincidir.

▬▬▬ PRECIO ▬▬▬

7 días gratis. Después, US$1.99 al mes o US$9.99 al año (o el equivalente en tu moneda). Si cancelas durante la prueba, no pagas nada. Cancela cuando quieras desde Google Play.

Deja de revisar la bandeja cada dos minutos.
```

**Qué se corrigió de la versión propuesta, y por qué:**
- Sin el bloque final de palabras clave ("Alarma de email, alerta de correo urgente…"): la política de metadatos de Google prohíbe las listas de palabras clave y es causa común de rechazo. Esas palabras ya aparecen dentro del texto.
- "En No Molestar" dice ahora "si le das ese permiso": sin él no está garantizado, y una promesa falsa en la ficha es motivo de rechazo.
- "Gmail, Outlook y otras" pasa a nombrar las apps que la app reconoce.
- Sin "Solo Android. iPhone no permite…": en Play Store todos los lectores tienen Android.
- Español neutro ("tú") en vez de voseo, igual que la app.

---

## Seguridad de los datos (Data Safety)

| Pregunta | Respuesta recomendada |
|---|---|
| ¿Tu app recopila o comparte alguno de los tipos de datos del usuario requeridos? | **No** |

Por qué, con las palabras exactas de Google
([Play Console Help, sección Data safety](https://support.google.com/googleplay/android-developer/answer/10787469?hl=en)):

- **El contenido de los correos no se declara.** Google define *"'Collect' means transmitting data from your app off a user's device"*, y aclara que *"User data accessed by your app that is only processed locally on the user's device and not sent off device does not need to be disclosed."* La app revisa las notificaciones y guarda la actividad reciente solo en el teléfono.
- **Los datos de pago no se declaran.** Google exime lo que recolecta un servicio de pagos como *"Google Play's billing system"* si *"Your app never accesses this information; and The payment service collects this information directly from the user, and collection is governed by that service's terms."* La app nunca ve la tarjeta: solo recibe si la suscripción está activa.

**La zona gris, para que decidas informado.** Google también exige declarar lo que recolecten las librerías de terceros incluidas en la app. La librería de pagos manda a Google estadísticas técnicas propias (por eso agrega el permiso de internet), y **Google no publica qué datos son**. Mi lectura es que quedan cubiertas por la exención del servicio de pagos, porque son parte del sistema de pagos de Google y se rigen por sus términos, pero no es una certeza. Si prefieres ir a lo seguro, la alternativa es declarar *"Información y rendimiento de la app → Diagnósticos"*, recolectado, no compartido, con fin *"Funcionalidad de la app"*. Declarar de más está permitido; declarar de menos no.

Si algún día se agrega algo que use internet por cuenta de la app (analíticas, informes de errores, un backend), **este formulario hay que revisarlo antes de publicar esa versión**.

---

## Declaraciones de permisos

### Alarma a pantalla completa (`USE_FULL_SCREEN_INTENT`) — la que sí es obligatoria

Desde Android 14, Google solo concede este permiso por defecto a apps cuya función principal es una alarma o recibir llamadas, y pide declararlo en **Contenido de la app → Intent de pantalla completa**. Opción: **Alarmas**.

Justificación:

```
Email Alarm is an alarm app. Its single purpose is to ring a loud, full-screen alarm when an email the user has designated as critical arrives on their device. Users create alarm rules; when a matching email arrives, the app shows a full-screen alarm over the lock screen and rings until the user stops it. It is the same behavior as an alarm clock, triggered by an email instead of a time.
```

Si Google no lo aprueba como alarma, **la app sigue funcionando**: el permiso deja de darse solo y la app se lo pide al usuario desde la lista de permisos, que ya maneja ese caso. Lo único que cambia es un paso más al configurarla.

### Acceso a notificaciones

No tiene formulario de declaración propio, pero el revisor lo mira. Este texto va en **Acceso a la app → Instrucciones** (junto con las de prueba de abajo), y sirve también si Google pregunta por el permiso. Describe exactamente lo que hace el código: una declaración inexacta es motivo de rechazo o suspensión.

```
WHY NOTIFICATION ACCESS IS REQUIRED
Email Alarm is an alarm clock for email. It must detect, in real time, the arrival of an email the user has designated as critical. We deliberately use NotificationListenerService instead of connecting to the user's email account: the app never signs in to any account, never requests Gmail API scopes, and never asks for or stores a password.

HOW THE DATA IS USED
Only notifications from the email apps the user enables (for example Gmail or Outlook) are read; all others are ignored. From each one the app reads the sender's name (and address, when the email app includes it), the subject, and the short message preview shown in the notification, and compares them on the device against the user's own alarm rules. The message preview is discarded right after that comparison. The sender, subject, app, time and result of the last 20 emails are kept in an on-device history so the user can verify the app works; the user can clear it at any time.

WHAT WE DO NOT DO
No notification data ever leaves the device. There is no server, no backend and no analytics. Nothing is shared with third parties. The app's only network connection is Google Play Billing, to check the subscription.

USER CONTROL
The user grants notification access in Android's system settings, chooses which email apps to listen to, and can revoke access at any time.

HOW TO TEST
No login is required. Open the app, tap "Enable" next to "Read notifications" and allow Email Alarm. Create an alarm with a keyword (for example "test"), then send an email containing that word to any Gmail account on the device: the alarm rings full screen. The "Now" button under "Test the alarm" rings it immediately without any email. An active subscription is required for real emails to ring; start the 7-day free trial from Settings (gear icon).
```

---

## Suscripción: cómo crearla en Play Console

**Requisito previo:** la cuenta de pagos de Google (merchant) configurada, y una versión con la librería de pagos ya subida a Prueba interna (ya está).

En **Monetizar → Productos → Suscripciones → Crear suscripción**:

| Campo | Valor | Por qué |
|---|---|---|
| ID del producto | **`email_alarm_pro`** | **Tiene que ser exactamente este**: es el que busca el código (`Suscripcion.PRODUCTO`). No se puede cambiar después. |
| Nombre | Email Alarm Pro | Lo ve el usuario en Google Play |

Dentro, **dos planes base**. Los dos van en la misma suscripción a propósito: así la prueba gratis es una sola por persona, y cambiar de mensual a anual es un cambio de plan, no una segunda suscripción.

| Campo | Plan anual | Plan mensual |
|---|---|---|
| ID del plan base | `anual` | `mensual` |
| Tipo | Renovación automática | Renovación automática |
| Período de facturación | 1 año | 1 mes |
| Precio | US$9.99 | US$1.99 |

Play convierte al resto de las monedas; se puede ajustar por país. El código calcula el "Ahorra X%" con los precios reales de cada país (con US$1.99 y US$9.99 da 58%).

En **cada** plan base, **Agregar oferta**:

| Campo | En el anual | En el mensual |
|---|---|---|
| ID de la oferta | `prueba-7-dias-anual` | `prueba-7-dias-mensual` |
| Elegibilidad | Adquisición de clientes nuevos: **nunca tuvo esta suscripción** | Igual |
| Fase | Prueba gratuita, 7 días | Prueba gratuita, 7 días |

La elegibilidad "nunca tuvo esta suscripción" abarca los dos planes: quien probó el mensual no puede volver a probar gratis con el anual.

Activa los dos planes base y las dos ofertas. El código arma el selector solo: el anual primero y marcado, con "Ahorra 58%"; cada plan muestra "7 días gratis" mientras la cuenta pueda usar la prueba.

**Para probar sin que te cobren:** en **Configuración → Pruebas de licencias**, agrega tu Gmail. Las compras de esa cuenta son de prueba y los plazos se aceleran (la prueba gratis dura minutos y un mes se renueva en unos 5 minutos), así se puede ver el ciclo completo (prueba → cobro → cancelación → vencida) en una tarde.

---

## Clasificación de contenido

Completar el cuestionario como **app de utilidad / productividad**, respondiendo "No" a violencia, contenido sexual, lenguaje, sustancias, apuestas e interacción entre usuarios. Resultado esperado: apta para todo público.

---

## Assets gráficos

| Asset | Archivo | Requisito de Play |
|---|---|---|
| Ícono | `icono-play-512.png` | 512×512 PNG |
| Gráfico destacado (en) | `grafico-destacado-en.png` | 1024×500 |
| Gráfico destacado (es) | `grafico-destacado-es.png` | 1024×500 |
| Capturas de teléfono (en) | `capturas-play/1..4-*-en.png` | 1080×1920, 4 capturas (mínimo 2, máximo 8; relación máxima 2:1) |
| Capturas de teléfono (es) | `capturas-play/1..4-*-es.png` | Igual, en la ficha en español |

Subirlas en orden (1 a 4): Play muestra primero la primera, y es la que más gente ve.

Para regenerar el ícono y los gráficos: `python play/generar_iconos.py` y después `bash play/renderizar.sh`.
Para regenerar las capturas: `bash play/capturas.sh` (emulador abierto, build debug instalado) y después `python play/marketing.py`.
