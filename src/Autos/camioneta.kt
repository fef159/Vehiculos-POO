package Vehiculos

import kotlin.math.PI

class Camioneta(
    override var Alto: Int,
    var Diametro: Int
) : Vehiculo(Alto = Alto, Ancho = Diametro, Largo = Diametro) {

    override var capacidad: Int
        get() = (Ancho / 2 * Largo / 2 * Alto / 1000 * PI).toInt()
        set(valor) {
            Alto = ((valor * 1000 / PI) / (Ancho / 2 * Largo / 2)).toInt()
        }

    override var carga = capacidad * 0.8
    override val tipo = "camioneta"
}
