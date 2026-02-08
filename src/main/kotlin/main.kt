fun main() {
    val likes: Int = 1071 //Количество лайков

    println("Понравилось " + likes +
            if (likes % 10 == 1 && likes % 100 != 11) " человеку" else " людям")
}