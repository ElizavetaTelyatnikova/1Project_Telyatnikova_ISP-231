class Square
{
    fun calculateArea(): Double
    {
        print("Введите сторону: ")
        val s = readln().toDouble()
        return s * s
    }
}