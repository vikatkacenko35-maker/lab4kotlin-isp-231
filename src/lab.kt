//import com.sun.jdi.ClassType
//import kotlin.math.sqrt
//
//fun main() {
//    val hello: () -> Unit = {println("hello")}
//    hello()
//    val attack = {enemy: String -> println("Attack ${enemy}") }
//    attack("Goblin")
//    val sum1 = fun(x:Int, y:Int): Int = x + y
//    val sum3 = {x:Int, y:Int -> x + y}
//    val sum4:  (Int, Int) -> Int = {x,y -> x + y}
//    val numbers = listOf(14,2,33,4,5)
//    val dobles = numbers.map {it * 2}
//    val dobles2 = numbers.map {it % 2 == 0}
//    val dobles22 = numbers.filter {it % 2 == 0}
//    println(dobles)
//    println(dobles2)
//    println(dobles22)
//    apple { it+50 }
//    val kills = createCounter()
//    println(kills())
//    println(kills())
//
////    greetplayer()
////    showchatmesssage("Good morning")
////    playearlevel(12, "vika")
////    createcharacter("vika", 56, "Old")
////    print(calcldab(50, 1.5))
////    Sum(10, 15.0)
////    val sum = fun(x: Int, y:Int): Int = x+y
////    println(sum)
//}
//fun apple(effect:(Int) -> Int){
//    val health = 100
//    println("health = ${effect(health)}")
//}
//fun createCounter():()->Int{
//    var count = 0
//    return {++count}
//}
//
//fun greetplayer() = println("Hello player!") //сокр
//fun showchatmesssage(text: String) = print(text)
//fun playearlevel(level: Int, name: String) = print("PLayer ${name}, helth ${level}")
//fun createcharacter (name: String, level:Int = 1, classType: String = "New") = println("$name, $level, ${classType}")
//fun calcldab(Damage:Int, multiplayer: Double):Int{
//    return (Damage * multiplayer).toInt()
//}
//fun showmass(text: String): Unit = println(text)
//fun Sum(a: Int, b: Int, c:Int): Int = a+b+c
//fun Sum(a: Double, b: Double): Double = a+b
//fun Sum(a: Int, b: Double): Double = a+b
//fun Sum(a: Double, b:Int ): Double = a+b
//val greet = fun(name: String) = println("$name")
