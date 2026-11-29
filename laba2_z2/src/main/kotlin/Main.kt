//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

// Задание 2

fun main() {
    println("выберите карту: Mcard | Maestro | VK Pay | Visa | Mir")
    val card = readLine()
    println("Введите сумму перевода: ")
    val sym :Double = readln().toDouble()
    if(sym === null){
        println("надо ввести сумму")
        return
    }

    when(card){
        "VK Pay" ->
            if(sym > 15000){
                println("дневной лемит на перевод по VK Pay: 15.000 руб")
            }else{
                println("Перевод ${sym} руб. Комиссия  0 руб. Переведено: ${sym}")
            }
    }
    if (sym > 150_000){
        println("дневной лемит на перевод: 150.000 руб")
        return
    } // лимит в день на все карты кроме vk pay
    else{
        println("Введите месяц(числом): ")
        val mes = readln().toInt()
        if (mes > 12 or mes === null){
            println("не коректный месяц")
            return
        } // проверяет коректность введеного месяца
        var sale = true
        if (mes % 2 === 1){
            println("В этом месяце акций нету")
            sale = false
        } // отвечает за акцию на перевод

        when (card){
            "Mcard" -> if (sym <= 75000){
                if(sale){
                    println("Перевод ${sym} руб. Комиссия 0")
                }
                else{
                    val com = sym * 0.006
                    println("Перевод ${sym} руб. Комиссия ${com + 20} руб. Переведено: ${sym - (com+20)}")
                }
            }
            else{
                val com = sym * 0.006
                println("Перевод ${sym} руб. Комиссия ${com + 20} руб. Переведено: ${sym - (com+20)}")
            }
            "Maestro" -> if (sym <= 75000){
                if(sale){
                    println("Перевод ${sym} руб. Комиссия 0")
                }
                else{
                    val com = sym * 0.006
                    println("Перевод ${sym} руб. Комиссия ${com + 20} руб. Переведено: ${sym - (com+20)}")
                }
            }
            else{
                val com = sym * 0.006
                println("Перевод ${sym }руб. Комиссия ${com + 20} руб. Переведено: ${sym - (com+20)}")
            }
            "Visa" -> if (sym * 0.0075 >= 35){
                val com = sym * 0.0075
                println("Перевод ${sym} руб. Комиссия ${com} руб. Переведено: ${sym - com}")
            }
            else{
                println("Перевод ${sym} руб. Комиссия ${35} руб. Переведено: ${sym - 35}")
            }
            "Mir" -> if (sym * 0.0075 >= 35){
                val com = sym * 0.0075
                println("Перевод ${sym} руб. Комиссия ${com} руб. Переведено: ${sym - com}")
            }
            else{
                println("Перевод ${sym} руб. Комиссия ${35} руб. Переведено: ${sym - 35}")
            }

        }
    }
}
// задание 1

//import java.io.Console

//fun main() {
//    println(agoToText(30))
//    println(agoToText(5 * 60))
//    println(agoToText(21 * 60))
//    println(agoToText(2 * 60 * 60))
//    println(agoToText(25 * 60 * 60))
//    println(agoToText(50 * 60 * 60))
//    println(agoToText(4 * 24 * 60 * 60))
//}
//
//fun agoToText(second : Int): String {
//    return when {
//        second in 0..60 -> "был(а) только что"
//        second in 61..(60 * 60) -> {
//            val minutes = second / 60
//            "был(а) $minutes ${minut(minutes)} назад"
//        }
//        second in (60 * 60 + 1)..(24 * 60 * 60) -> {
//            val hours = second / (60 * 60)
//            "был(а) в сети $hours ${hr(hours)} назад"
//        }
//        second in (24 * 60 * 60 + 1)..(2 * 24 * 60 * 60) -> "был(а) вчера"
//        second in (2 * 24 * 60 * 60 + 1)..(3 * 24 * 60 * 60) -> "был(а) позавчера"
//        else -> "был(а) давно"
//    }
//}
//
//fun minut(minutes: Int): String {
//    return when {
//        minutes % 10 == 1 && minutes % 100 != 11 -> "минуту"
//        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "минуты"
//        else -> "минут"
//    }
//}
//
//fun hr(hours: Int): String {
//    return when {
//        hours % 10 == 1 && hours % 100 != 11 -> "час"
//        hours % 10 in 2..4 && hours % 100 !in 12..14 -> "часа"
//        else -> "часов"
//    }
//}