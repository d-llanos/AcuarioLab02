package acuario

import kotlin.math.PI
// creamos una clase acuario
open class Acuario( open var largo: Int = 100, open var ancho: Int = 20, open var alto:Int = 40) {

    open var volumen: Int
        get() = ancho * alto * largo / 1000
        // se actualiza el valor que da el usuario
        set(valor) {
            alto = (valor * 1000)/(ancho * largo)
        }
    open val forma = "rectangulo"
    open var agua: Double = 0.0
        get() = volumen * 0.9


    // Creamos una funcion que llama a los atributos
    fun imprimirTamano(){
        println(
            "Ancho: $ancho cm " +
            "Largo: $largo cm " +
            "Alto: $alto cm "

        )
        println("Volumen: $volumen l Agua: $agua l (${agua/volumen*100.0}%) lienzo")
    }

    // bloques init
    // Init se ejecuta
    init {
        println("Inicializando Acuario")
    }

    constructor(numeroPeces:Int) : this(){
        // 2000 cm3 por pez + espacio extra para que no se derrame
        val tanque = numeroPeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }

}

class TanqueTorre (override var alto: Int, var diametro: Int):
        Acuario(alto=alto, ancho = diametro, largo = diametro){
    override var volumen: Int
        get() = (ancho/2 * largo/2 * alto / 1000 * PI).toInt()
        set(valor){
            alto = ((valor * 1000 / PI)/(ancho/2*largo/2)).toInt()
        }
    override var agua = volumen *0.8
    override val forma = "cilindro"

}