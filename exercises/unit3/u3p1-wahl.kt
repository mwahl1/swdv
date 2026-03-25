// Marshal Wahl

enum class DinnerCourse {
    APPETIZER, SALADS_AND_SOUPS, MAIN, DESSERT
}

val courseNames = mapOf(
    DinnerCourse.APPETIZER to "Appetizer",
    DinnerCourse.SALADS_AND_SOUPS to "Salads and Soups",
    DinnerCourse.MAIN to "Main",
    DinnerCourse.DESSERT to "Dessert"
)

data class MenuItem(
    val name: String,
    val course: DinnerCourse,
    val price: Double
)

val MenuItem.itemAndPrice: String
    get() = "$name, $$price"

val menuItems = listOf(
    MenuItem("Truffle Fries", DinnerCourse.APPETIZER, 9.0),
    MenuItem("Crispy Calamari", DinnerCourse.APPETIZER, 14.0),
    MenuItem("Garden Green Salad", DinnerCourse.SALADS_AND_SOUPS, 10.0),
    MenuItem("Classic Caesar", DinnerCourse.SALADS_AND_SOUPS, 12.0),
    MenuItem("Tomato Basil Bisque", DinnerCourse.SALADS_AND_SOUPS, 8.0),
    MenuItem("Pan-Seared Salmon", DinnerCourse.MAIN, 26.0),
    MenuItem("Wild Mushroom Pasta", DinnerCourse.MAIN, 22.0),
    MenuItem("Braised Short Rib", DinnerCourse.MAIN, 30.0),
    MenuItem("The Signature Burger", DinnerCourse.MAIN, 22.0),
    MenuItem("Warm Chocolate Lava Cake", DinnerCourse.DESSERT, 9.0),
    MenuItem("New York Cheesecake", DinnerCourse.DESSERT, 8.0)
)

fun main() {
    val menuGroups = menuItems.groupBy { it.course }
    
    menuGroups.forEach { (course, items) ->
        println(courseNames[course])
        items.sortedBy { it.price }.forEach {
            println(it.itemAndPrice)
        }
        println()
    }
    
    println("Less expensive options")
    menuItems.filter { it.course == DinnerCourse.MAIN && it.price < 25.0 }.forEach {
        println(it.itemAndPrice)
    }
    println()
    
    val allItems = menuItems.sortedBy { it.name }.fold("") { total, item ->
        total + item.name + ","
    }.removeSuffix(",")
    println("All Items")
    println(allItems)
    println()
    
    val coursesPrinted = mutableSetOf<DinnerCourse>()
    val sortedByPrice = menuItems.sortedBy { it.price }
    for (item in sortedByPrice) {
        if (item.course !in coursesPrinted) {
            println(item.itemAndPrice)
            coursesPrinted.add(item.course)
        }
    }
}