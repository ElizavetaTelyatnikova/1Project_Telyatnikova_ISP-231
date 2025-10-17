class Trape
{
    fun calculateArea(): Double
    {
        print("Введите верхнее основание: ")
        val osn1 = readln().toDouble()
        print("Введите нижнее основание: ")
        val osn2 = readln().toDouble()
        print("Введите высоту: ")
        val height = readln().toDouble()
        return 0.5 * (osn1 + osn2) * height
    }
}