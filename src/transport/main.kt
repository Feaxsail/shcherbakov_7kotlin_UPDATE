package transport

fun main() {
    val transports = listOf<Transport>(
        Horse("Ночька"),
        Dragon("ДК", speed = 150),
        Boat("пудж"),
        Teleport("тп на хг"),
        Horse("Курьер", speed = 70, capacity = 1)
    )

    println("Система транспорта:")

    for (transport in transports) {
        transport.describe()
        transport.move()
        transport.specialAbility()
    }
}