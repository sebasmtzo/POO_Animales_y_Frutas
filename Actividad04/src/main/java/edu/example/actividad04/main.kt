package edu.example.actividad04

fun main() {
    val sabana = Habitat("Sabana", 30.0, "africa")
    val granja = Habitat("Granja", 22.0, "Mexico")
    val campo = Habitat("Campo", 20.0, "Mexico")

    val cuidadorZoo = Cuidador("Samu", 10, "Felinos")
    val granjero = Cuidador("Kessler", 5, "Aves")
    val ganadero = Cuidador("El Bro", 15, "Ganado")

    val leon = Leon("Leon", 5, 190.0, sabana, cuidadorZoo)
    val gallina = Gallina("Gallina", 2, 3.0, granja, granjero)
    val vaca = Vaca("Vaca", 4, 500.0, campo, ganadero)

    val origenManzana = Origen("Mexico", "Chihuahua", "Productor Norte")
    val origenPlatano = Origen("Ecuador", "Guayas", "BananaCorp")
    val origenNaranja = Origen("Espana", "Valencia", "CitrusFarm")

    val infoManzana = InformacionNutricional(52.0, 10.0, 2.4, 0.3)
    val infoPlatano = InformacionNutricional(96.0, 12.0, 2.6, 1.3)
    val infoNaranja = InformacionNutricional(47.0, 9.0, 2.4, 0.9)

    val manzana = Manzana(origenManzana, infoManzana)
    val platano = Platano(origenPlatano, infoPlatano)
    val naranja = Naranja(origenNaranja, infoNaranja)

    val lista = listOf(leon, gallina, vaca, manzana, platano, naranja)

    for (obj in lista) {

        when (obj) {

            is Animal -> {
                obj.mostrarInfo()
            }

            is Fruta -> {
                println("Fruta: ${obj.nombre}")
                println("Color: ${obj.color}")
                println("Sabor: ${obj.tipoSabor()}")
                println("Origen: ${obj.origen.pais}")
            }
        }

        if (obj is Comestible) {
            println("Comestible: Si")
            println("Forma de comer: ${obj.formaDeComer()}")
            println("Calorias: ${obj.caloriasAportadas()}")
        } else {
            println("Comestible: No")
        }

        println("----------------------")
    }
}