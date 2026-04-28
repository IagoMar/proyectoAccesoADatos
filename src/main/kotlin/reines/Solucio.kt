package org.example.reines

/**
 * Representa una solució vàlida del problema de les N reines.
 *
 * @property posicions llista on l'índex és la fila i el valor la columna
 *           on hi ha la reina. La mida de la llista és la mida del tauler.
 */
data class Solucio(val posicions: List<Int>) {

    val mida: Int get() = posicions.size

    /**
     * Renderitza el tauler com una cadena multilínia, marcant amb 'Q' la
     * casella de la reina i amb '.' la resta.
     */
    fun dibuixa(): String {
        val sb = StringBuilder()
        for (fila in 0 until mida) {
            for (col in 0 until mida) {
                sb.append(if (posicions[fila] == col) "Q " else ". ")
            }
            sb.append('\n')
        }
        return sb.toString()
    }

    override fun toString(): String = posicions.toString()
}
