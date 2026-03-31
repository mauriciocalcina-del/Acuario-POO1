package acuario

fun construirAcuario() {
    val acuario1 = Acuario()
    acuario1.imprimirTamano()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()

    val acuario3 = Acuario(largo = 110, alto = 35)
    acuario3.imprimirTamano()

    val acuario4 = Acuario(numeroDePeces = 29)
    acuario4.imprimirTamano()

    val torre = TanqueTorre(alto = 40, diametro = 25)
    torre.imprimirTamano()
}

fun construirPeces() {
    val tiburon = Tiburon()
    val pezPayaso = PezPayaso()

    println("Tiburón: color ${tiburon.color}")
    tiburon.comer()

    println("Pez Payaso: color ${pezPayaso.color}")
    pezPayaso.comer()
}

fun probarMascotas() {
    val perro = Perro("Firulais")
    val gato = Gato("Michi")
    val perroDomestico = PerroDomestico("Bobby")

    println("Perro: ${perro.nombre}")
    perro.sonido()

    println("Gato: ${gato.nombre}")
    gato.sonido()

    println("Perro Doméstico: ${perroDomestico.nombre}")
    perroDomestico.sonido()
    perroDomestico.comer()
}

fun main() {
    println("=== ACUARIOS ===")
    construirAcuario()

    println("\n=== PECES ===")
    construirPeces()

    println("\n=== MASCOTAS ===")
    probarMascotas()
}