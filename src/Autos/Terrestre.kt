package Vehiculos

// Clase abstracta
abstract class VehiculoTerrestre {
    abstract val color: String
}

// Interfaz
interface AccionVehiculo {
    fun mover()
}

// Implementaciones
class Auto : VehiculoTerrestre(), AccionVehiculo {
    override val color: String = "rojo"
    override fun mover() {
        println("El auto se desplaza por carretera")
    }
}

class Moto : VehiculoTerrestre(), AccionVehiculo {
    override val color: String = "negro"
    override fun mover() {
        println("La moto zigzaguea en el trafico")
    }
}
