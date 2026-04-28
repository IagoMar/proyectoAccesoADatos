package org.example.reines

/**
 * Resolutor del problema de les N reines mitjançant backtracking.
 *
 * API pública:
 *  - [cercaSolucions]      inicia la cerca.
 *  - [numSolucions]        retorna quantes solucions s'han trobat.
 *  - [visualitzaSolucio]   imprimeix i retorna les solucions.
 */
class Reines {

    private var tauler: Tauler = Tauler(1)
    private var numMaxim: Int? = null
    private val solucions: MutableList<Solucio> = mutableListOf()

    /**
     * Inicia la cerca de totes les combinacions vàlides de col·locar [nFiles]
     * reines en un tauler [nFiles] x [nFiles]. Si es passa [numMaxim] la cerca
     * es deté en trobar aquest nombre de solucions.
     */
    fun cercaSolucions(nFiles: Int, numMaxim: Int? = null) {
        require(numMaxim == null || numMaxim > 0) { "numMaxim ha de ser positiu" }
        this.tauler = Tauler(nFiles)
        this.numMaxim = numMaxim
        solucions.clear()
        backtracking(fila = 0)
    }

    /**
     * Algorisme recursiu: per a la [fila] actual prova totes les columnes,
     * descarta les que provoquen conflicte i avança a la fila següent.
     * Retorna `true` quan s'ha assolit el límit [numMaxim] per propagar
     * l'aturada per la pila de crides.
     */
    private fun backtracking(fila: Int): Boolean {
        if (limitAssolit()) return true

        if (fila == tauler.mida) {
            solucions.add(tauler.aSolucio())
            return limitAssolit()
        }

        for (col in 0 until tauler.mida) {
            if (tauler.esPosicioValida(fila, col)) {
                tauler.colocaReina(fila, col)
                if (backtracking(fila + 1)) return true
                tauler.retiraReina(fila)
            }
        }
        return false
    }

    private fun limitAssolit(): Boolean =
        numMaxim != null && solucions.size >= numMaxim!!

    /**
     * @return nombre total de solucions trobades en l'última cerca.
     */
    fun numSolucions(): Int = solucions.size

    /**
     * Retorna les solucions trobades. Si [numSolucioAVisualitzar] és null,
     * retorna totes; en cas contrari, retorna només la solució indicada
     * (índex 1..numSolucions). En tots dos casos també les imprimeix.
     */
    fun visualitzaSolucio(numSolucioAVisualitzar: Int? = null): List<Solucio> {
        if (numSolucioAVisualitzar == null) {
            println("Total de solucions: ${solucions.size}")
            solucions.forEachIndexed { i, sol -> imprimeix(i + 1, sol) }
            return solucions.toList()
        }

        require(numSolucioAVisualitzar in 1..solucions.size) {
            "numSolucioAVisualitzar fora de rang (1..${solucions.size})"
        }
        val solucio = solucions[numSolucioAVisualitzar - 1]
        imprimeix(numSolucioAVisualitzar, solucio)
        return listOf(solucio)
    }

    private fun imprimeix(num: Int, solucio: Solucio) {
        println("\nSolució #$num: $solucio")
        print(solucio.dibuixa())
    }
}
