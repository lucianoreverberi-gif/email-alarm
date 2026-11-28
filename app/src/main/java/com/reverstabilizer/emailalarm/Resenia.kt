package com.reverstabilizer.emailalarm

import android.app.Activity
import android.content.Context
import com.google.android.play.core.review.ReviewManagerFactory

/**
 * Pedir la resena de Play, y pedirla en el unico momento en que tiene sentido.
 *
 * Por que importa: en la busqueda de Play el orden lo decide sobre todo el
 * volumen de calificaciones, y contra una app con miles ningun texto de ficha
 * alcanza. Pedirla es la unica palanca que mueve ese numero.
 *
 * **No se pide sobre la alarma.** Esa pantalla aparece de madrugada, sobre el
 * bloqueo, y la persona lo unico que quiere es apagarla y seguir durmiendo.
 * Un dialogo ahi se cierra de mal humor, que es peor que no preguntar: Play
 * cuenta el intento igual. Lo que se hace es **anotar** que la alarma sono y
 * se apago, y recien pedirla cuando la persona abre la app por su cuenta, que
 * es la pausa natural que recomienda Google.
 *
 * Tampoco se pregunta antes "te gusta la app?" para filtrar a los contentos:
 * Google lo prohibe expresamente y es motivo de baja de la ficha.
 */
object Resenia {

    private const val ARCHIVO = "resenia"
    private const val CLAVE_ALARMAS = "alarmas_apagadas"
    private const val CLAVE_ULTIMO_PEDIDO = "ultimo_pedido"

    /**
     * Cuantas alarmas tienen que haber sonado antes de pedir nada.
     *
     * Tres y no una: con una sola la persona todavia no sabe si la app le
     * sirve, y una resena pedida antes de tiempo es una de una estrella.
     */
    const val ALARMAS_MINIMAS = 3

    /** Entre un pedido y el siguiente. Play ademas tiene su propio tope. */
    const val ESPERA_ENTRE_PEDIDOS = 120L * 24 * 60 * 60 * 1000

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(ARCHIVO, Context.MODE_PRIVATE)

    /**
     * Decide si corresponde pedir. Sin Android adentro, para poder probarla.
     *
     * `ultimoPedido` en 0 significa que nunca se pidio.
     */
    fun toca(alarmasApagadas: Int, ultimoPedido: Long, ahora: Long): Boolean {
        if (alarmasApagadas < ALARMAS_MINIMAS) return false
        if (ultimoPedido == 0L) return true
        // Un reloj que se fue para atras no puede dejar el pedido trabado para
        // siempre, ni habilitar uno nuevo cada vez que la persona abre la app.
        val transcurrido = ahora - ultimoPedido
        return transcurrido >= ESPERA_ENTRE_PEDIDOS || transcurrido < 0
    }

    /**
     * Una alarma sono y la persona la apago. Se llama desde la pantalla de
     * alarma, que no muestra nada: solo suma uno.
     */
    fun anotarAlarmaApagada(context: Context) {
        val p = prefs(context)
        p.edit()
            .putInt(CLAVE_ALARMAS, p.getInt(CLAVE_ALARMAS, 0) + 1)
            .apply()
    }

    /**
     * Si corresponde, le pide a Play que muestre su dialogo.
     *
     * El intento se anota **antes** de saber si el dialogo aparecio, a
     * proposito: Play tiene una cuota propia y cuando la pasa no muestra nada
     * y contesta exito igual, sin forma de distinguirlo. Si solo contaramos
     * los que se ven, volveriamos a intentar en cada apertura y la cuota no se
     * recuperaria nunca.
     *
     * Cualquier falla se traga: un telefono sin Play Store existe, y quedarse
     * sin resena no es motivo para que la app se caiga al abrirse.
     */
    fun pedirSiCorresponde(activity: Activity) {
        val p = prefs(activity)
        val ahora = System.currentTimeMillis()
        if (!toca(p.getInt(CLAVE_ALARMAS, 0), p.getLong(CLAVE_ULTIMO_PEDIDO, 0L), ahora)) return
        p.edit().putLong(CLAVE_ULTIMO_PEDIDO, ahora).apply()
        try {
            val manager = ReviewManagerFactory.create(activity)
            manager.requestReviewFlow().addOnCompleteListener { pedido ->
                if (!pedido.isSuccessful) return@addOnCompleteListener
                if (activity.isFinishing || activity.isDestroyed) return@addOnCompleteListener
                try {
                    manager.launchReviewFlow(activity, pedido.result)
                } catch (e: Exception) {
                    Registro.w("Resenia: no se pudo mostrar el dialogo: $e")
                }
            }
        } catch (e: Exception) {
            Registro.w("Resenia: Play no esta disponible: $e")
        }
    }
}
