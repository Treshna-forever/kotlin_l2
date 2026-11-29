import java.io.Console

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println(agoToText(30))
    println(agoToText(5 * 60))
    println(agoToText(21 * 60))
    println(agoToText(2 * 60 * 60))
    println(agoToText(25 * 60 * 60))
    println(agoToText(50 * 60 * 60))
    println(agoToText(4 * 24 * 60 * 60))
}

fun agoToText(second : Int): String {
    return when {
        second in 0..60 -> "был(а) только что"
        second in 61..(60 * 60) -> {
            val minutes = second / 60
            "был(а) $minutes ${minut(minutes)} назад"
        }
        second in (60 * 60 + 1)..(24 * 60 * 60) -> {
            val hours = second / (60 * 60)
            "был(а) в сети $hours ${hr(hours)} назад"
        }
        second in (24 * 60 * 60 + 1)..(2 * 24 * 60 * 60) -> "был(а) вчера"
        second in (2 * 24 * 60 * 60 + 1)..(3 * 24 * 60 * 60) -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

fun minut(minutes: Int): String {
    return when {
        minutes % 10 == 1 && minutes % 100 != 11 -> "минуту"
        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "минуты"
        else -> "минут"
    }
}

fun hr(hours: Int): String {
    return when {
        hours % 10 == 1 && hours % 100 != 11 -> "час"
        hours % 10 in 2..4 && hours % 100 !in 12..14 -> "часа"
        else -> "часов"
    }
}