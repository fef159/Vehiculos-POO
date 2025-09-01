package Vehiculos

fun construirVehiculos() {
    val v1 = Vehiculo()
    v1.imprimirDetalles()

    val v2 = Vehiculo(Ancho = 200)
    v2.imprimirDetalles()

    val v3 = Vehiculo(Alto = 160, Largo = 450)
    v3.imprimirDetalles()

    val v4 = Vehiculo(pasajeros = 5)
    v4.imprimirDetalles()

    val camioneta = Camioneta(Diametro = 250, Alto = 180)
    camioneta.imprimirDetalles()
}

fun crearVehiculos() {
    val auto = Auto()
    val moto = Moto()

    println("El auto es de color: ${auto.color}")
    auto.mover()

    println("La moto es de color: ${moto.color}")
    moto.mover()

    val flota: List<AccionVehiculo> = listOf(auto, moto)
    println("— Todos los vehiculos se mueven —")
    flota.forEach { it.mover() }
}

fun main() {
    construirVehiculos()
    println("\n=================\n")
    crearVehiculos()
}
