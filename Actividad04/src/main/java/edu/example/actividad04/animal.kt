package edu.example.actividad04

abstract class Animal(
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val habitat: Habitat,
    val cuidador: Cuidador
)
{
    abstract fun hacerSonido(): String;

    fun mostrarInfo()
    {
        println("Animal: $nombre")
        println("Edad: $edad")
        println("Peso: $peso kg")
        println("Habitat: ${habitat.tipo}")
        println("Region: ${habitat.region}")
        println("Cuidador: ${cuidador.nombre}")
        println("Sonido: ${hacerSonido()}")
    }
}



class Leon(
    nombre: String,
    edad: Int,
    peso: Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador) {

    override fun hacerSonido() = "Rugido"
}

class Gallina(
    nombre: String,
    edad: Int,
    peso: Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador), Comestible {

    override fun hacerSonido() = "Cacareo"

    override fun formaDeComer() = "Cocida"

    override fun caloriasAportadas() = 239.0
}

class Vaca(
    nombre: String,
    edad: Int,
    peso: Double,
    habitat: Habitat,
    cuidador: Cuidador
) : Animal(nombre, edad, peso, habitat, cuidador), Comestible {

    override fun hacerSonido() = "Mugido"

    override fun formaDeComer() = "Carne"

    override fun caloriasAportadas() = 250.0
}