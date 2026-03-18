fun main() {

     //While loop

    var num = 20

    while (num <= 25){
        println("Number is $num")
        num ++
    }

    //For Loop
    for (x in 30..40){
        println("Number : $x")
    }

    for (letter in 'a'..'d'){
        println("My letter is $letter")
    }

    // Arrays
    var cars = arrayOf("Volvo","Mercedes","Toyota","Audi")

    for (car in cars){
        println(car)
    }

    //Break and Continue
    var jum = 20

    while (jum <= 25){
        println("Number is $jum")
        jum ++
        if (jum ==23){
            break
        }
    }

















}