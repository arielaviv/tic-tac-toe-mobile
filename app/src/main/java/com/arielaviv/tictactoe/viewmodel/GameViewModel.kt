package com.arielaviv.tictactoe.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class Player {
    X, O
}

enum class GameState {
    PLAYING,
    X_WINS,
    O_WINS,
    DRAW
}

data class GameUiState(
    val board: List<Player?> = List(9) { null },
    val currentPlayer: Player = Player.X,
    val gameState: GameState = GameState.PLAYING
)

class GameViewModel : ViewModel() {
    var uiState by mutableStateOf(GameUiState())
        private set

    fun onCellClick(index: Int) {
        if (uiState.board[index] != null || uiState.gameState != GameState.PLAYING) {
            return
        }

        val newBoard = uiState.board.toMutableList()
        newBoard[index] = uiState.currentPlayer

        val winner = checkWinner(newBoard)
        val gameState = when {
            winner == Player.X -> GameState.X_WINS
            winner == Player.O -> GameState.O_WINS
            newBoard.all { it != null } -> GameState.DRAW
            else -> GameState.PLAYING
        }

        val nextPlayer = if (uiState.currentPlayer == Player.X) Player.O else Player.X

        uiState = uiState.copy(
            board = newBoard,
            currentPlayer = if (gameState == GameState.PLAYING) nextPlayer else uiState.currentPlayer,
            gameState = gameState
        )
    }

    fun resetGame() {
        uiState = GameUiState()
    }

    private fun checkWinner(board: List<Player?>): Player? {
        val winPatterns = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )

        for (pattern in winPatterns) {
            val (a, b, c) = pattern
            if (board[a] != null && board[a] == board[b] && board[b] == board[c]) {
                return board[a]
            }
        }
        return null
    }
}
