class Triangle1
{
    fun calculateArea(): Double
    {
        print("Введите основание: ")
        val osn = readln().toDouble()
        print("Введите высоту: ")
        val height = readln().toDouble()
        return 0.5 * osn * height
    }
}