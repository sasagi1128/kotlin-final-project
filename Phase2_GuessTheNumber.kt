fun playGame(range: Int): Int {
    val secretNumber = (1..range).random()
    var attempts = 0
    val maxAttempts = 3

    println("\nGuess a number from 1 to $range (You have $maxAttempts chances)")

    while (attempts < maxAttempts) {
        print("Your guess: ")
        val userNumber = readLine()!!.toInt()
        attempts++

        if (secretNumber > userNumber) {
            println("Greater than $userNumber (${maxAttempts - attempts} chances left)")
        } else if (secretNumber < userNumber) {
            println("Less than $userNumber (${maxAttempts - attempts} chances left)")
        } else {
            println("You win!! You got it in $attempts attempt(s)!")
            return attempts
        }
    }

    println("You lose haha")
    println("The secret number was $secretNumber")
    return -1
}

fun main() {
    println("Welcome to the game")
    println("<Guess the Number>")

    var totalWins = 0
    var totalLosses = 0

    while (true) {
        println("\nSelect difficulty:")
        println("1. Easy (1 to 10)")
        println("2. Medium (1 to 50)")
        println("3. Hard (1 to 100)")
        print("Your choice: ")

        val difficulty = readLine()!!.toInt()
        val range = when (difficulty) {
            1 -> 10
            2 -> 50
            3 -> 100
            else -> 10
        }

        val result = playGame(range)
        if (result != -1) totalWins++ else totalLosses++

        println("\nScore so far: $totalWins win(s), $totalLosses loss(es)")
        print("Play again? (yes/no): ")
        val again = readLine()!!.trim().lowercase()
        if (again != "yes") break
    }

    println("\nThanks for playing!")
    println("Final Score: $totalWins win(s), $totalLosses loss(es)")
}