import kotlin.math.pow
import kotlin.math.sqrt
class Hexagon
{
    fun calculateArea(): Double
    {
        print("Введите длину стороны: ")
        val s = readln().toDouble()
        return (3 * sqrt(3.0) / 2) * s.pow(2)
    }
}