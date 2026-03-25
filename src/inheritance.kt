open class Animal{

    var age = 2
    var gender = "Male"

}
open class Horse : Animal(){
    fun movement(){
        println("Horse is galloping")
    }

}
class Cat: Horse(){
    fun sound(){
        println("Meow!! Meow!!")
    }

}
//open makes a class public or inheritable
fun main() {

    var a = Animal()
    var h = Horse()
    var c = Cat()


}