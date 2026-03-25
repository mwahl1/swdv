fun main() {
    var price = 10.0
    var taxRate = 0.1
    var discount5 = flatDiscount(5.0)
    var discount20 = flatDiscount(20.0)
    var bestDiscount = betterOf(studentDiscount, discount5)

    println("original price: $$price, tax rate: $taxRate")
    println("no discount: $${calculateCost(price, taxRate, noDiscount)}")
    println("student price: $${calculateCost(price, taxRate, studentDiscount)}")
    println("$5 off price: $${calculateCost(price, taxRate, discount5)}")
    println("$20 off price: $${calculateCost(price, taxRate, discount20)}")
    println("Best discount price: $${calculateCost(price, taxRate, bestDiscount)}")
    println()

    price = 100.0
    taxRate = 0.0
    println("original price: $$price, tax rate: $taxRate")
    println("no discount: $${calculateCost(price, taxRate, noDiscount)}")
    println("student price: $${calculateCost(price, taxRate, studentDiscount)}")
    println("$5 off price: $${calculateCost(price, taxRate, discount5)}")
    println("$20 off price: $${calculateCost(price, taxRate, discount20)}")
    println("Best discount price: $${calculateCost(price, taxRate, bestDiscount)}")
    println()
}

val noDiscount: (Double) -> Double = { price ->
    price
}




val studentDiscount: (Double) -> Double = { price ->
    price * 0.9
}

fun flatDiscount(amount: Double): (Double) -> Double {
    return { price ->
        val adjustedPrice = price - amount
        if (adjustedPrice < 0) 0.0 else adjustedPrice
    }

}





fun betterOf(discount1: (Double) -> Double, discount2: (Double) -> Double): (Double) -> Double {
    return { price ->
        val price1 = discount1(price)
        val price2 = discount2(price)
        if (price1 < price2) price1 else price2
    }
}



fun calculateCost(price: Double, taxRate: Double, discount: (Double) -> Double): Double {
    val adjustedPrice = discount(price)
    val tax = adjustedPrice * taxRate
    return adjustedPrice + tax
}