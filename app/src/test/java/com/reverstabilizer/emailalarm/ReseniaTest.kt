package com.reverstabilizer.emailalarm

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * La decision de cuando pedir la resena.
 *
 * Se prueba aparte del SDK de Play porque es la parte que puede fallar en
 * silencio: si pide de mas, molesta y se lleva estrellas; si no pide nunca,
 * no se nota hasta que pasan meses sin calificaciones nuevas.
 */
class ReseniaTest {

    private val ahora = 1_800_000_000_000L

    @Test
    fun `no pide antes de que suenen suficientes alarmas`() {
        for (alarmas in 0 until Resenia.ALARMAS_MINIMAS) {
            assertFalse(
                "con $alarmas alarmas no tendria que pedir",
                Resenia.toca(alarmas, 0L, ahora)
            )
        }
    }

    @Test
    fun `pide la primera vez al llegar al minimo`() {
        assertTrue(Resenia.toca(Resenia.ALARMAS_MINIMAS, 0L, ahora))
    }

    @Test
    fun `no vuelve a pedir dentro de la espera`() {
        val reciente = ahora - Resenia.ESPERA_ENTRE_PEDIDOS + 1
        assertFalse(Resenia.toca(50, reciente, ahora))
    }

    @Test
    fun `vuelve a pedir pasada la espera`() {
        val viejo = ahora - Resenia.ESPERA_ENTRE_PEDIDOS
        assertTrue(Resenia.toca(50, viejo, ahora))
    }

    @Test
    fun `un reloj adelantado y vuelto atras no deja el pedido trabado`() {
        // El telefono anoto el pedido con la fecha corrida hacia adelante.
        // Sin este caso, toca() devolveria false hasta que el tiempo real
        // alcance esa fecha, que pueden ser anios.
        val futuro = ahora + 365L * 24 * 60 * 60 * 1000
        assertTrue(Resenia.toca(50, futuro, ahora))
    }

    @Test
    fun `la espera es de 120 dias`() {
        assertTrue(Resenia.ESPERA_ENTRE_PEDIDOS == 120L * 24 * 60 * 60 * 1000)
    }
}
