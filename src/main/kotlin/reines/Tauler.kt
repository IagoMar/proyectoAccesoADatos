package org.example.reines

import kotlin.math.abs

/**
 * Tauler de mida [mida] x [mida] sobre el qual es col·loquen les reines.
 *
 * Estat mutable: emmagatzema, per a cada fila ja processada, la columna
 * on s'ha posat la reina (-1 si encara no n'hi ha cap). Aquesta classe
 * encapsula tota la lògica geomètrica (validar posicions, col·locar i
 * retirar reines, generar la solució resultant).
 */
class Tauler(val mida: Int) {

    init {
        require(mida > 0) { "La mida del tauler ha de ser positiva" }
    }

    private val columnaPerFila = IntArray(mida) { -1 }

    /**
     * Comprova que col·locar una reina a ([fila], [col]) no entri en conflicte
     * amb cap altra reina ja col·locada en files anteriors (mateixa columna
     * o qualsevol de les dues diagonals).
     */
    fun esPosicioValida(fila: Int, col: Int): Boolean {
        for (i in 0 until fila) {
            val c = columnaPerFila[i]
            if (c == col) return false
            if (abs(c - col) == fila - i) return false
        }
        return true
    }

    fun colocaReina(fila: Int, col: Int) {
        columnaPerFila[fila] = col
    }

    fun retiraReina(fila: Int) {
        columnaPerFila[fila] = -1
    }

    /**
     * Captura l'estat actual del tauler com una [Solucio] immutable.
     */
    fun aSolucio(): Solucio = Solucio(columnaPerFila.toList())
}
