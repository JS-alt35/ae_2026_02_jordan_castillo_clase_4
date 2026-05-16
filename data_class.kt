/*** Comentario descriptivo del programa ***/
// Kotlin utiliza tipado estático
// Siempre declarar variables con su tipo correspondiente
// Programación Orientada a Objetos (POO)

data class Client(
    val clientId: Long,
    val clientName: String,
    val clientEmail: String
)

fun main() {

    val client = Client(
        clientId = 1L,
        clientName = "Lucía",
        clientEmail = "lucia@gmail.com"
    )

    println(client)
}