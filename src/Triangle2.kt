import kotlin.math.sqrt
class Triangle2
{
    fun calculateArea(): Double
    {
        print("Введите сторону a: ")
        val a = readln().toDouble()
        print("Введите сторону b: ")
        val b = readln().toDouble()
        print("Введите сторону c: ")
        val c = readln().toDouble()
        val p = (a + b + c) / 2 // полупериметр
        return sqrt(p * (p - a) * (p - b) * (p - c))
    }
}