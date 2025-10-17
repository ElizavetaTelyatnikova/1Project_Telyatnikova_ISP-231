fun main() {
    var isValid = true
    while (isValid)
    {
        println("Калькулятор площадей геометрических фигур")
        println("Выберите фигуру:")
        println("1. Круг")
        println("2. Прямоугольник")
        println("3. Квадрат")
        println("4. Треугольник (по основанию и высоте)")
        println("5. Треугольник (по трем сторонам)")
        println("6. Трапеция")
        println("7. Ромб (по диагоналям)")
        println("8. Параллелограмм")
        println("9. Эллипс")
        println("10. Шестиугольник")
        print("Введите номер фигуры: ")
        try {
            val n = readln().toInt()
            val area: Double = when (n) {
                1 -> Circle().calculateArea()
                2 -> Rectangle().calculateArea()
                3 -> Square().calculateArea()
                4 -> Triangle1().calculateArea()
                5 -> Triangle2().calculateArea()
                6 -> Trape().calculateArea()
                7 -> Rhombus().calculateArea()
                8 -> Parallelogram().calculateArea()
                9 -> Ellipse().calculateArea()
                10 -> Hexagon().calculateArea()
                else -> {
                    println("Нет такого варианта ответа.")
                    continue
                }
            }
            println("Площадь фигуры: $area")
            print("Хотите посчитать еще раз? (да/нет): ")
            val answer = readln().lowercase()
            if (answer == "нет") {
                isValid = false
            }
        }
        catch (e: Exception)
        {
            println("Ошибка: ${e.message}")
        }
    }
    println("Работа программы завершена.")
}


