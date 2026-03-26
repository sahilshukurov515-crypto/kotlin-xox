fun main() {
    val board = Array(3) { CharArray(3) { ' ' } }
    var currentPlayer = 'X'
    var gameOver = false

    println("Xoş gəlmisiniz! Tic-Tac-Toe oyununa başlayırıq.")
    println("Oyuncular: X və O")
    println("Hərəkət etmək üçün sətir və sütun nömrəsini daxil edin (1-3).")

    while (!gameOver) {
        printBoard(board)
        println("Oyuncu $currentPlayer, növbənizdir. Sətir və sütun daxil edin (məsələn, 1 2): ")
        val input = readLine()?.split(" ")?.map { it.toIntOrNull() }
        if (input == null || input.size != 2 || input[0] == null || input[1] == null ||
            input[0] !in 1..3 || input[1] !in 1..3 || board[input[0]!! - 1][input[1]!! - 1] != ' ') {
            println("Yanlış daxiletmə. Yenidən cəhd edin.")
            continue
        }
        val row = input[0]!! - 1
        val col = input[1]!! - 1
        board[row][col] = currentPlayer

        if (checkWin(board, currentPlayer)) {
            printBoard(board)
            println("Təbriklər! Oyuncu $currentPlayer qazandı!")
            gameOver = true
        } else if (isDraw(board)) {
            printBoard(board)
            println("Oyun bərabərədir!")
            gameOver = true
        } else {
            currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
        }
    }
}

fun printBoard(board: Array<CharArray>) {
    println("  1 2 3")
    for (i in 0..2) {
        print("${i + 1} ")
        for (j in 0..2) {
            print("${board[i][j]} ")
        }
        println()
    }
}

fun checkWin(board: Array<CharArray>, player: Char): Boolean {
    // Rows
    for (i in 0..2) {
        if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true
    }
    // Columns
    for (j in 0..2) {
        if (board[0][j] == player && board[1][j] == player && board[2][j] == player) return true
    }
    // Diagonals
    if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true
    if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true
    return false
}

fun isDraw(board: Array<CharArray>): Boolean {
    for (row in board) {
        for (cell in row) {
            if (cell == ' ') return false
        }
    }
    return true
}