package Vehiculos

open class Vehiculo(
    open var Ancho: Int = 180, // cm
    open var Alto: Int = 150,  // cm
    open var Largo: Int = 400  // cm
) {

    open var capacidad: Int
        get() = Ancho * Alto * Largo / 1000 // en litros
        set(valor) {
            Alto = (valor * 1000) / (Ancho * Largo)
        }

    open val tipo: String = "vehiculo"
    open var carga: Double = 0.0
        get() = capacidad * 0.9 // 90% de carga útil

    init {
        println()
        println("Inicializando vehiculo...")
    }

    constructor(pasajeros: Int) : this() {
        val espacio = pasajeros * 1500 * 1.2 // 1500 L por pasajero + 20% extra
        Alto = (espacio / (Largo * Ancho)).toInt()
    }

    fun imprimirDetalles() {
        println(tipo)
        println("Ancho: $Ancho cm Alto: $Alto cm Largo: $Largo cm")
        println("Capacidad: $capacidad L Carga util: $carga L (${carga / capacidad * 100.0}% utilizado)")
    }
}
