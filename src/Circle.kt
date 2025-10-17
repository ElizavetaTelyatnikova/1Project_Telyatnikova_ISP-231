import kotlin.math.PI
class Circle
{
    fun calculateArea(): Double
    {
        print("Введите радиус: ")
        val r = readln().toDouble()
        return PI * r * r
    }
}