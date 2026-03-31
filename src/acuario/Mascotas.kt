package acuario

open class Animal(open var nombre: String) {
    open fun sonido() {
        println("Sonido genérico")
    }
}

interface AccionAnimal {
    fun comer()
}

open class Perro(nombre: String) : Animal(nombre) {
    override fun sonido() {
        println("Guau")
    }
}

class Gato(nombre: String) : Animal(nombre) {
    override fun sonido() {
        println("Miau")
    }
}

class PerroDomestico(nombre: String) : Perro(nombre), AccionAnimal {
    override fun comer() {
        println("Come croquetas")
    }
}