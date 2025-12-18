import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


suspend fun main() {
    menu()
}

suspend fun menu() {
    while (true) {
        println("Введите время через которое прозвенит каждый из 3 будильников, по примеру (5 7 10)\nEnter чтобы использовать шаблонные значения")
        val input = readln()

        var firstClockTime: Long
        var secondClockTime: Long
        var thirdClockTime: Long

        if (input == "") {
            firstClockTime = 5000L
            secondClockTime = 7000L
            thirdClockTime = 10000L
        }
        else {
            try {
                val times = input.split(" ")

                firstClockTime = times[0].toLong() * 1000
                secondClockTime = times[1].toLong() * 1000
                thirdClockTime = times[2].toLong() * 1000

            } catch (_: Exception) {
                println("Некорректный ввод")
                continue
            }
        }
        alarmClock(firstClockTime, secondClockTime, thirdClockTime)
        break
    }
}
suspend fun alarmClock(firstClockTime: Long, secondClockTime: Long, thirdClockTime: Long,): Unit = coroutineScope{
    launch {
        delay(firstClockTime)
        println("первый будильник начал свою работу")
        repeat(5){
            println("1")
            delay(1000)
        }
    }
    launch {
        delay(secondClockTime)
        println("второй будильник начал свою работу")
        repeat(5){
            println("2")
            delay(1000)
        }
    }
    launch {
        delay(thirdClockTime)
        println("третий будильник начал свою работу")
        repeat(5){
            println("3")
            delay(1000)
        }
    }
}