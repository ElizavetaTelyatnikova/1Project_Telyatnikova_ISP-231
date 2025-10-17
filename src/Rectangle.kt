class Rectangle
{
    fun calculateArea(): Double
    {
        print("Введите длину: ")
        val length = readln().toDouble()
        print("Введите ширину: ")
        val width = readln().toDouble()
        return length * width
    }
}