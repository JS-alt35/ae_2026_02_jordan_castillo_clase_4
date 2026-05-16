/*** Comentario descriptivo del sistema ***/
// Kotlin maneja tipado fuerte y estático
// Las variables deben declararse correctamente
// Aplicación basada en Programación Orientada a Objetos

data class Worker(
    val workerId: Long,
    val workerName: String,
    val workerEmail: String,
    val workerLevel: Int,
    val workerEnabled: Boolean
)

fun main() {

    val worker1 = Worker(
        workerId = 1L,
        workerName = "Mateo",
        workerEmail = "mateo@gmail.com",
        workerLevel = 8,
        workerEnabled = true
    )

    println(worker1)

    if (worker1.workerEnabled) {
        println("El trabajador ${worker1.workerName} está habilitado")
    } else {
        println("El trabajador ${worker1.workerName} no está habilitado")
    }

    val workerStatus: String = if (worker1.workerEnabled) {
        "Activo"
    } else {
        "Inactivo"
    }

    println("Estado del trabajador: $workerStatus")

    val worker2 = Worker(
        workerId = 2L,
        workerName = "Valeria",
        workerEmail = "valeria@gmail.com",
        workerLevel = 10,
        workerEnabled = true
    )

    val worker3 = Worker(
        workerId = 3L,
        workerName = "Jorge",
        workerEmail = "jorge@gmail.com",
        workerLevel = 9,
        workerEnabled = false
    )

    val workers = listOf(worker1, worker2, worker3)

    println(workers)

    for (worker in workers) {

        if (worker.workerEnabled) {

            println("${worker.workerName} - ${worker.workerLevel}")
        }
    }
}