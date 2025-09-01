package acuario
// Funcion main, que llama la funcion crear
fun main() {
    construirAcuario()
}
// Creamos una instanca de la clase
fun construirAcuario(){
    val acuario1 = Acuario() // Se crea un objeto
    acuario1.imprimirTamano()
    val acuario2 = Acuario(ancho = 25) // se usa los parametros
    acuario2.imprimirTamano()
    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()
    val acuario4 = Acuario(ancho = 25,alto = 35, largo = 110)
    acuario4.imprimirTamano()

    val acuario6 = Acuario(numeroPeces=29)
    acuario6.imprimirTamano()

    val acuario7 = Acuario(numeroPeces=29)
        acuario7.imprimirTamano()
        acuario7.volumen = 70
        acuario7.imprimirTamano()

    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamano()

    val miAcuario = Acuario(ancho = 25, alto = 25, largo = 40)
    miAcuario.imprimirTamano()
    val miTorre = TanqueTorre(diametro = 25, alto =40)
    miTorre.imprimirTamano()
}
