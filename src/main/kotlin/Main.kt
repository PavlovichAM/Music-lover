fun calculateFinalPrice(amount: Double, isRegular: Boolean): Int {
    // Расчёт базовой скидки
    val baseDiscount = when {
        amount <= 1000 -> 0.0
        amount <= 10000 -> 100.0
        else -> amount * 0.05
    }

    // Стоимость после базовой скидки
    var finalPrice = amount - baseDiscount

    // Дополнительная скидка для постоянных покупателей
    if (isRegular) {
        finalPrice *= 0.99
    }

    // Округление до целого числа
    return finalPrice.toInt()
}

fun main() {
    // Тестовые случаи
    val testCases = listOf(
        Triple(500.0, false, "Обычная покупка 500 руб."),
        Triple(500.0, true, "Постоянная покупка 500 руб."),
        Triple(5000.0, false, "Обычная покупка 5 000 руб."),
        Triple(5000.0, true, "Постоянная покупка 5 000 руб."),
        Triple(15000.0, false, "Обычная покупка 15 000 руб."),
        Triple(15000.0, true, "Постоянная покупка 15 000 руб.")
    )

    for ((amount, isRegular, description) in testCases) {
        val finalPrice = calculateFinalPrice(amount, isRegular)
        println("$description: итоговая стоимость — $finalPrice руб.")
    }
}