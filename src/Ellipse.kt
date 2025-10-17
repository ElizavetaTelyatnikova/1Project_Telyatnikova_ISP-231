import kotlin.math.PI
class Ellipse
{
    fun calculateArea(): Double
    {
        print("Введите большую полуось: ")
        val a = readln().toDouble()
        print("Введите малую полуось: ")
        val b = readln().toDouble()
        return PI * a * b
    }
}