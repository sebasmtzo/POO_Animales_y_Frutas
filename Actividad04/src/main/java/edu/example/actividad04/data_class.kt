package edu.example.actividad04

interface Comestible{
    fun formaDeComer(): String
    fun caloriasAportadas(): Double
}

data class Habitat(
    val tipo: String,
    val temperaturaPromedio: Double,
    val region: String
)

data class Cuidador(
    val nombre: String,
    val aniosExperiencia: Int,
    val especialidad: String
)

data class Origen(
    val pais: String,
    val region: String,
    val productor: String
)

data class InformacionNutricional(
    val calorias: Double,
    val azucar: Double,
    val fibra: Double,
    val proteinas: Double
)