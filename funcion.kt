/*** Comentario multilínea sobre el programa ***/
// Kotlin es un lenguaje orientado a objetos
// Las variables deben declararse con su tipo
// Programación Orientada a Objetos (POO)

/// Clase práctica - Gestión de usuarios ///

data class User(
    val code: Long,
    val fullName: String,
    val contact: String,
    val score: Int,
    val enabled: Boolean
)

fun evaluateUser(user: User): String {
    return when (user.score) {
        in 9..10 -> "Excelente"
        in 7..8 -> "Aceptable"
        in 0..6 -> "Insuficiente"
        else -> "Calificación incorrecta"
    }
}

fun main() {

    val user1 = User(
        code = 101L,
        fullName = "Carlos",
        contact = "carlos@gmail.com",
        score = 7,
        enabled = true
    )

    println(user1)

    if (user1.enabled) {
        println("El usuario ${user1.fullName} está habilitado")
    } else {
        println("El usuario ${user1.fullName} no está habilitado")
    }

    val currentState: String = if (user1.enabled) {
        "Disponible"
    } else {
        "No disponible"
    }

    println("Estado actual: $currentState")

    val user2 = User(
        code = 102L,
        fullName = "María",
        contact = "maria@gmail.com",
        score = 10,
        enabled = true
    )

    val user3 = User(
        code = 103L,
        fullName = "Pedro",
        contact = "pedro@gmail.com",
        score = 5,
        enabled = false
    )

    val usersList = listOf(user1, user2, user3)

    println(usersList)

    for (user in usersList) {

        val evaluation = evaluateUser(user)

        if (user.enabled) {
            println("${user.fullName} - ${user.score} - $evaluation")
        }

        println("${user.fullName}: $evaluation")
    }
}