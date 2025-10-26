fun main() {
    val matrix = Array(5) { IntArray(5) }
    println("Введите массив 5x5 (5 строк по 5 чисел через пробел):")
    for (i in 0 until 5) {
        print("Строка ${i + 1}: ")
        val input = readLine()
        if (input == null || input.isEmpty()) {
            println("Ничего не введено.")
            return
        }
        val numbers = input.split(" ")
        if (numbers.size != 5) {
            println("Введите ровно 5 чисел через пробел!")
            return
        }
        for (j in 0 until 5) {
            val number = numbers[j].toIntOrNull()
            if (number == null) {
                println("Введите корректные числа!")
                return
            }
            matrix[i][j] = number
        }
    }
    println("\nВведенный массив:")
    printMatrix(matrix)
    if (isSymmetric(matrix)) {
        println("Массив симметричен относительно главной диагонали")
    } else {
        println("Массив не симметричен относительно главной диагонали")
    }
}
fun isSymmetric(matrix: Array<IntArray>): Boolean {
    for (i in 0 until 5) {
        for (j in i + 1 until 5) {
            if (matrix[i][j] != matrix[j][i]) {
                return false
            }
        }
    }
    return true
}
fun printMatrix(matrix: Array<IntArray>) {
    for (i in 0 until 5) {
        for (j in 0 until 5) {
            print("${matrix[i][j]}\t")
        }
        println()
    }
}