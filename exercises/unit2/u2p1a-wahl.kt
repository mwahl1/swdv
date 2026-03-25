

fun printScoreUsingIf(score: Int) {
    if (score == 1) {
        println("Beginning")
    } else if (score == 2) {
        println("Developing")
    } else if (score == 3) {
        println("Accomplished")
    } else if (score == 4) {
        println("Exemplary")
    } else {
        println("Unknown")
    }
}





fun printScoreUsingWhen(score: Int) {
    when (score) {
        1 -> println("Beginning")
        2 -> println("Developing")
        3 -> println("Accomplished")
        4 -> println("Exemplary")
        else -> println("Unknown")
    }
}






fun getScoreUsingIf(score: Int): String {
    return if (score == 1) {
        "Beginning"
    } else if (score == 2) {
        "Developing"
    } else if (score == 3) {
        "Accomplished"
    } else if (score == 4) {
        "Exemplary"
    } else {
        "Unknown"
    }
}





fun getScoreUsingWhen(score: Int): String {
    return when (score) {
        1 -> "Beginning"
        2 -> "Developing"
        3 -> "Accomplished"
        4 -> "Exemplary"
        else -> "Unknown"
    }
}






fun getScoreUsingWhenOrDefault(score: Int?): String {
    return when (score) {
        null -> "Not entered"
        1 -> "Beginning"
        2 -> "Developing"
        3 -> "Accomplished"
        4 -> "Exemplary"
        else -> "Unknown"
    }
}





fun getStringInfo(value: String?): Int {
    return value?.length ?: -1
}





fun greaterThan10(value: Double): String {
    return if (value > 10.0) "$value is greater than 10" else "$value is less than 10"
}