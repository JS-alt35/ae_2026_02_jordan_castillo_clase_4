/*** Comentario principal del programa ***/
// Kotlin es un lenguaje de tipado fuerte y estático
// Siempre declarar correctamente los tipos
// Ejemplo de Programación Orientada a Objetos

data class Employee(
    val code: Long,
    val fullName: String,
    val emailAddress: String,
    val score: Int,
    val active: Boolean
)

fun getEmployeePerformance(employee: Employee): String {
    return when (employee.score) {
        in 9..10 -> "Excelente"
        in 7..8 -> "Bueno"
        in 0..6 -> "Deficiente"
        else -> "Puntaje inválido"
    }
}

fun main() {

    val employee1 = Employee(
        code = 1L,
        fullName = "Carlos",
        emailAddress = "carlos@gmail.com",
        score = 8,
        active = true
    )

    println(employee1)

    if (employee1.active) {
        println("El empleado ${employee1.fullName} está activo")
    } else {
        println("El empleado ${employee1.fullName} no está activo")
    }

    val employeeStatus: String = if (employee1.active) {
        "Activo"
    } else {
        "Inactivo"
    }

    println("Estado del empleado: $employeeStatus")

    val employee2 = Employee(
        code = 2L,
        fullName = "María",
        emailAddress = "maria@gmail.com",
        score = 10,
        active = true
    )

    val employee3 = Employee(
        code = 3L,
        fullName = "Pedro",
        emailAddress = "pedro@gmail.com",
        score = 5,
        active = false
    )

    val employees = listOf(employee1, employee2, employee3)

    println(employees)

    for (employee in employees) {

        if (employee.active) {
            println("${employee.fullName} - ${employee.score}")
        }

        val performanceResult = getEmployeePerformance(employee)

        println("${employee.fullName}: $performanceResult")
    }
}