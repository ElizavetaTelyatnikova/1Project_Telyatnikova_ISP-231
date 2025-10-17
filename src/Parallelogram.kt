class Parallelogram
{
    fun calculateArea(): Double
    {
        print("Введите основание: ")
        val osn3 = readln().toDouble()
        print("Введите высоту: ")
        val height = readln().toDouble()
        return osn3 * height
    }
}