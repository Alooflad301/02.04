fun main() {
    println("Введите два числа и операцию (например: 12.5 * 3.4):")
    val input = readLine()

    if (input.isNullOrBlank()) {
        println("Ошибка: введена пустая строка.")
        return
    }

    val parts = input.trim().split(" ")
    if (parts.size != 3) {
        println("Ошибка: введите данные в формате: число1 число2 операция")
        return
    }

    val (num1Str, num2Str, operation) = parts

    val num1 = num1Str.toDoubleOrNull()
    val num2 = num2Str.toDoubleOrNull()

    if (num1 == null || num2 == null) {
        println("Ошибка: оба числа должны быть вещественными.")
        return
    }

    val result = when (operation) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" -> {
            if (num2 == 0.0) {
                println("Ошибка: деление на ноль невозможно.")
                return
            } else {
                num1 / num2
            }
        }
        else -> {
            println("Ошибка: неизвестная операция. Используйте +, -, *, /")
            return
        }
    }
    println("Результат: $result")
}