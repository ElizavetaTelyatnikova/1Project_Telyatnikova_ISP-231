class Rhombus
{
    fun calculateArea(): Double
    {
        print("Введите первую диагональ: ")
        val c = readln().toDouble()
        print("Введите вторую диагональ: ")
        val d = readln().toDouble()
        return 0.5 * c * d
    }
}