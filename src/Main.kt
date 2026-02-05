//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val resultado = convertirNota(nota=80.0,curso="Fisica")
    println(resultado)
}
fun convertirNota(nota: Double, curso: String): String {
    if (nota < 0 || nota > 100) {
        return "Error: nota inválida (" + nota + "). Debe estar entre 0 y 100."
    }

    var letra = ""
    var descripcion = ""

    if (nota >= 90) {
        letra = "A"
        descripcion = "Excelente"
    } else if (nota >= 80) {
        letra = "B"
        descripcion = "Notable"
    } else if (nota >= 70) {
        letra = "C"
        descripcion = "Aprobado"
    } else if (nota >= 60) {
        letra = "D"
        descripcion = "Aprobado mínimo"
    } else {
        letra = "F"
        descripcion = "Reprobado"
    }

    return "Curso: " + curso +
            " | Nota: " + nota +
            " → " + letra +
            " (" + descripcion + ")"
}