fun main() {
    println("Welcome to the game")
    println("<Guess the Number>")
    println("From 1 to 10")

    val secretNumber = (1..10).random()
    var attempts = 3

    while (attempts > 0) {
        print("Your guess: ")

        val userNumber = readLine()!!.toInt()

        if (secretNumber > userNumber) {
            println("Greater than $userNumber")
            attempts--
        } else if (secretNumber < userNumber) {
            println("Less than $userNumber")
            attempts--
        } else {
            println("You win!!")
            break
        }
    }

    if (attempts == 0) {
        println("You lose haha")
        println("The secret number was $secretNumber")
    }
}
