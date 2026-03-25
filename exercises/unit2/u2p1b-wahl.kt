import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

// remove the quotes from below to return no errors, i don't know if you want us to turn this in with this function or not, but here it is. i run my code with it 

"""fun main() {
    var circle = Circle()
    circle.setPosition(20.0, 30.0)
    circle.radius = 12.5

    println(circle.getDescription())

    circle.movePosition(1.0, -1.0)
    println(circle.getDescription())
    circle.movePosition(200.0, -200.0)
    println(circle.getDescription())
    circle.centerOn(10.0, 20.0)
    println(circle.getDescription())

    var rectangle = Rectangle()
    rectangle.x = 75.0
    rectangle.y = -50.0
    rectangle.width = 20.6
    rectangle.height = 30.8
    println(rectangle.getDescription())
    rectangle.width = 40.0
    rectangle.height = 50.0
    rectangle.centerOn(10.0, 20.0)
    println(rectangle.getDescription())

    rectangle.setPosition(200.0, -200.0)
    println(rectangle.getDescription())
}"""

class RangeRegulator(
    initialValue: Double,
    private val minValue: Double,
    private val maxValue: Double
) : ReadWriteProperty<Any?, Double> {

    var fieldData = initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Double {
        return fieldData
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Double) {
        if (value in minValue..maxValue) {
            fieldData = value
        }
    }
}

open class Shape(val name: String) {

    var x by RangeRegulator(initialValue = 0.0, minValue = -100.0, maxValue = 100.0)
    var y by RangeRegulator(initialValue = 0.0, minValue = -100.0, maxValue = 100.0)

    fun setPosition(x: Double, y: Double) {
        this.x = x
        this.y = y
    }

    fun movePosition(dx: Double, dy: Double) {
        this.x = this.x + dx
        this.y = this.y + dy
    }

    open fun centerOn(x: Double, y: Double) {
        setPosition(x, y)
    }

    open fun getDescription(): String {
        return "$name at position ($x, $y)"
    }
}

class Circle : Shape("circle") {

    var radius = 10.0

    override fun getDescription(): String {
        return super.getDescription() + ", radius is $radius"
    }
}

class Rectangle : Shape("rectangle") {

    var width = 10.0
    var height = 10.0

    override fun centerOn(x: Double, y: Double) {
        val newX = x - (width / 2)
        val newY = y - (height / 2)
        setPosition(newX, newY)
    }

    override fun getDescription(): String {
        return super.getDescription() + ", width is $width, height is $height"
    }
}