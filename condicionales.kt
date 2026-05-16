/*** Comentario general de la aplicación ***/
// Kotlin es un lenguaje con tipado fuerte y estático
// Es recomendable declarar siempre los tipos de datos
// Ejemplo básico usando POO

data class Employee(
    val employeeId: Long,
    val employeeName: String,
    val employeeEmail: String,
    val employeeScore: Int,
    val employeeActive: Boolean
)

fun main() {

    val employee = Employee(
        employeeId = 1L,
        employeeName = "Sofía",
        employeeEmail = "sofia@gmail.com",
        employeeScore = 8,
        employeeActive = true
    )

    println(employee)

    if (employee.employeeActive) {
        println("El empleado ${employee.employeeName} está activo")
    } else {
        println("El empleado ${employee.employeeName} no está activo")
    }
}