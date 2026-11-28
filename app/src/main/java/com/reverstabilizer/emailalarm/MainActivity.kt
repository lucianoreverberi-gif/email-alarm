package com.reverstabilizer.emailalarm

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.reverstabilizer.emailalarm.ui.theme.EmailalarmTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    // El idioma tiene que estar puesto antes de que se lea el primer texto.
    // En Android 13+ esto no hace nada: ahi el idioma lo aplica el sistema.
    override fun attachBaseContext(base: android.content.Context) {
        super.attachBaseContext(Idioma.envolver(base))
    }


    private val permisos = mutableStateOf<List<EstadoDePermiso>>(emptyList())
    private val appsEscuchadas = mutableStateOf<Set<String>>(emptySet())
    private val appsSinSenal = mutableStateOf<Set<String>>(emptySet())
    private val planes = mutableStateOf<List<Suscripcion.Plan>>(emptyList())

    /** Hasta cuando estan pausadas las alarmas; 0 si no hay pausa. */
    private val pausaHasta = mutableLongStateOf(0L)

    private val pedirPermisoNotificaciones =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) {
            permisos.value = Permisos.revisarTodos(this)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        pedirNotificacionesSiHaceFalta()

        appsEscuchadas.value = Ajustes.appsEscuchadas(this)
        pausaHasta.longValue = Pausa.hasta(this)
        Suscripcion.inicializar(this)
        val instaladas = AppsDeCorreo.instaladas(this)

        setContent {
            EmailalarmTheme {
                val base = remember { BaseDeDatos.obtener(this) }
                val reglas by remember { base.reglaDao().observarTodas() }
                    .collectAsState(initial = emptyList())
                val detecciones by remember { base.deteccionDao().observarUltimas() }
                    .collectAsState(initial = emptyList())
                val suscripcion by Suscripcion.estadoFlujo.collectAsState()
                // En su propio flujo y no derivado del estado: al suscribirse
                // teniendo un codigo puesto el estado no se mueve (ACTIVA
                // antes y despues) pero esto si cambia. Ver codigoVenceFlujo.
                val codigoVence by Suscripcion.codigoVenceFlujo.collectAsState()
                val scope = rememberCoroutineScope()

                var enAjustes by rememberSaveable { mutableStateOf(false) }
                // El boton "atras" del telefono vuelve de Ajustes a la principal.
                BackHandler(enabled = enAjustes) { enAjustes = false }

                // Hay dos planes: suscribirse lleva a Ajustes, donde se elige
                // (y donde se explica si Play no responde).
                val suscribirse: () -> Unit = { enAjustes = true }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (enAjustes) {
                        PantallaAjustes(
                            suscripcion = suscripcion,
                            planes = planes.value,
                            onVolver = { enAjustes = false },
                            onComprar = { plan -> scope.launch { Suscripcion.comprar(this@MainActivity, plan) } },
                            codigoVence = codigoVence,
                            onCanjearCodigo = { codigo -> Suscripcion.canjearCodigo(this@MainActivity, codigo) },
                            onGestionarSuscripcion = { Suscripcion.abrirGestion(this@MainActivity) },
                            onDetenerAlarma = { Alarma.detener() },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        PantallaPrincipal(
                            permisos = permisos.value,
                            appsInstaladas = instaladas,
                            appsEscuchadas = appsEscuchadas.value,
                            appsSinSenal = appsSinSenal.value,
                            reglas = reglas,
                            detecciones = detecciones,
                            suscripcion = suscripcion,
                            pausaHasta = pausaHasta.longValue,
                            onPausar = { duracion ->
                                Pausa.pausar(this@MainActivity, duracion)
                                pausaHasta.longValue = Pausa.hasta(this@MainActivity)
                            },
                            onReactivar = {
                                Pausa.reactivar(this@MainActivity)
                                pausaHasta.longValue = 0L
                            },
                            onResolverPermiso = { permiso -> permiso.intent?.let { startActivity(it) } },
                            onCambiarApp = { paquete, activada ->
                                val nuevas = appsEscuchadas.value.toMutableSet().apply {
                                    if (activada) add(paquete) else remove(paquete)
                                }
                                appsEscuchadas.value = nuevas
                                Ajustes.guardarAppsEscuchadas(this@MainActivity, nuevas)
                            },
                            onGuardarRegla = { regla ->
                                scope.launch {
                                    val dao = base.reglaDao()
                                    if (regla.id == 0L) dao.guardar(regla) else dao.actualizar(regla)
                                }
                            },
                            onCambiarActiva = { regla, activa ->
                                scope.launch { base.reglaDao().actualizar(regla.copy(activa = activa)) }
                            },
                            onBorrarRegla = { regla -> scope.launch { base.reglaDao().borrar(regla) } },
                            onProbarAhora = { Alarma.probarAhora(this@MainActivity) },
                            onProbarDespues = {
                                Alarma.probarDespues(this@MainActivity)
                                Toast.makeText(
                                    this@MainActivity,
                                    R.string.test_alarm_scheduled,
                                    Toast.LENGTH_LONG
                                ).show()
                            },
                            onSuscribirse = { suscribirse() },
                            onBorrarHistorial = { scope.launch { base.deteccionDao().borrarTodo() } },
                            onAbrirAjustes = { enAjustes = true },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Se revisan al volver de Ajustes del sistema, asi la pantalla queda al dia sola.
        permisos.value = Permisos.revisarTodos(this)
        // Aca y no en un flujo: el silencio se mide en dias, no cambia mientras
        // la pantalla esta abierta, y al volver de prender las notificaciones de
        // la app de correo conviene que el aviso ya no este.
        appsSinSenal.value = Ajustes.appsSinSenal(this)
        // Al volver a la app la pausa puede haber vencido, o la persona puede
        // haberla reactivado desde la notificacion.
        pausaHasta.longValue = Pausa.hasta(this)
        // Al volver de la hoja de pago o de la pantalla de suscripciones de
        // Play, el estado puede haber cambiado.
        lifecycleScope.launch {
            Suscripcion.verificar(this@MainActivity)
            planes.value = Suscripcion.planes(this@MainActivity)
        }
        // Ultimo, y solo si ya sonaron varias alarmas: este es el momento
        // tranquilo que Google pide para el dialogo, no la pantalla de alarma.
        Resenia.pedirSiCorresponde(this)
    }

    /** Desde Android 13 hace falta permiso para que la app muestre notificaciones propias. */
    private fun pedirNotificacionesSiHaceFalta() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        val concedido = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED
        if (!concedido) pedirPermisoNotificaciones.launch(Manifest.permission.POST_NOTIFICATIONS)
    }
}
