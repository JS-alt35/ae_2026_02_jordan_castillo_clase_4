/*** Comentario general del programa ***/
// Kotlin utiliza tipado estático y fuerte
// Siempre definir el tipo de dato
// Programación Orientada a Objetos

data class Employee(
    val employeeId: Long,
    val employeeName: String,
    val employeeEmail: String,
    val performance: Int,
    val available: Boolean
)

fun main() {

    val employee = Employee(
        employeeId = 10L,
        employeeName = "Luis",
        employeeEmail = "luis@gmail.com",
        performance = 9,
        available = true
    )

    println(employee)

    if (employee.available) {
        println("El empleado ${employee.employeeName} está disponible")
    } else {
        println("El empleado ${employee.employeeName} no está disponible")
    }

    // Uso del IF como expresión
    val employeeStatus: String = if (employee.available) {
        "Habilitado"
    } else {
        "Deshabilitado"
    }

    println("Estado del empleado: $employeeStatus")
}