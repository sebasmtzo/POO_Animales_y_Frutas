package edu.example.actividad04

enum class TipoSabor
{
    Dulce, Acido, Citrico, Amargo
}

abstract class Fruta(
    val nombre: String,
    val color: String,
    val peso: Double,
    val nivelDureza: Int,
    val origen: Origen,
    val infoNutricional: InformacionNutricional
) {

    abstract fun tipoSabor(): TipoSabor
    abstract fun formaDeComer(): String
    abstract fun caloriasAportadas(): Double
}



class Manzana(
    origen: Origen,
    info: InformacionNutricional
) : Fruta("Manzana",
    "Roja",
    0.2,
    7,
    origen,
    info),
    Comestible
{
    override fun tipoSabor() = TipoSabor.Dulce
    override fun formaDeComer() = "Cruda o en postres"
    override fun caloriasAportadas() = infoNutricional.calorias
}

class Platano(
    origen: Origen,
    info: InformacionNutricional
) : Fruta(
    "Platano",
    "Amarillo",
    0.25,
    9,
    origen,
    info),
    Comestible
{
    override fun tipoSabor() = TipoSabor.Dulce
    override fun formaDeComer() = "Crudo o en licuados"
    override fun caloriasAportadas() = infoNutricional.calorias
}

class Naranja(
    origen: Origen,
    info: InformacionNutricional
) : Fruta(
    "Naranja",
    "Naranja",
    0.22,
    6,
    origen,
    info),
    Comestible
{
    override fun tipoSabor() = TipoSabor.Citrico
    override fun formaDeComer() = "En jugo o gajos"
    override fun caloriasAportadas() = infoNutricional.calorias
}