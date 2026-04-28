package org.example

import org.example.reines.Reines

fun main() {
    val nFiles = demanaEnter(
        missatge = "Mida del tauler (N): ",
        validador = { it > 0 },
        errorMsg = "Has d'introduir un enter positiu."
    )

    val reines = Reines()

    reines.cercaSolucions(nFiles = nFiles)
    println("Nombre de solucions per a $nFiles reines: ${reines.numSolucions()}")

    if (reines.numSolucions() > 0) reines.visualitzaSolucio(1)

    println("\n--- Cerca amb numMaxim = 1000 ---")
    reines.cercaSolucions(nFiles = nFiles, numMaxim = 1000)
    reines.visualitzaSolucio()
}


private fun demanaEnter(missatge: String, validador: (Int) -> Boolean, errorMsg: String): Int {
    while (true) {
        print(missatge)
        val entrada = readLine()?.trim()?.toIntOrNull()
        if (entrada != null && validador(entrada)) return entrada
        println(errorMsg)
    }
}
