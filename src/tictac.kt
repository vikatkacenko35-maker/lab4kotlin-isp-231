import kotlin.random.Random

fun main(){
    val board = Array(3){ Array(3) {' '} }
    var player ='X'
    var moves = 0
    println("You are - X against computer - 0")
    printBoard(board)
    while (true){
        if (player == 'X'){
            println("Enter stroky and stolb: ")
            val row = readln().toInt()
            val col = readln().toInt()
            if (row !in 0..2 || col !in 0..2){
                println("try again")
                continue
            }
            if (board[row][col] != ' '){
                println("try again")
                continue
            }
            board[row][col] = player
        }else{
            println("Computer turn")
            val (row, col) = ComputerHod(board)
            println("computer choose: $row $col")
            board[row][col] = player

        }
        moves++
        printBoard(board)
        if (CheckWin(board, player)){
            println(if (player == 'X') "You Win" else "Comp Win")
            break
        }else if (moves == 9){
            println("Nothing")
            break
        }

        player = if (player == 'X') 'O' else 'X'
    }
    println("Game is over")

}
fun printBoard(board: Array<Array<Char>>){
    println(" 0 1 2")
    for (i in board.indices){
        print("$i")
        println(board[i].joinToString ("|") {if (it == ' ') "_" else it.toString() })
    }
    println()
}
fun CheckWin(board: Array<Array<Char>>, playe: Char): Boolean {
    for (i in 0..2) {
        if (board[i][0] == playe && board[i][1] == playe && board[i][2] == playe) {
            return true
        }
        if (board[0][i] == playe && board[1][i] == playe && board[2][i] == playe) {
            return true
        }
        if (board[0][0] == playe && board[1][1] == playe && board[2][2] == playe) {
            return true
        }
        if (board[0][2] == playe && board[1][1] == playe && board[2][0] == playe) {
            return true
        }
    }
    return false
}
fun ComputerHod(board: Array<Array<Char>>): Pair<Int, Int>{
    val emptycol = mutableListOf<Pair<Int, Int>>()
    for(i in 0..2){
        for (j in 0..2){
            if (board[i][j] == ' '){
                emptycol.add(Pair(i,j))
            }
        }
    }
    return emptycol[Random.nextInt(emptycol.size)]
}