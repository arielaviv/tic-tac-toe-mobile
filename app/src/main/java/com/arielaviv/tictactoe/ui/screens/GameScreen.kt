package com.arielaviv.tictactoe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.arielaviv.tictactoe.R
import com.arielaviv.tictactoe.ui.theme.BackgroundColor
import com.arielaviv.tictactoe.ui.theme.ButtonColor
import com.arielaviv.tictactoe.ui.theme.GridColor
import com.arielaviv.tictactoe.ui.theme.OColor
import com.arielaviv.tictactoe.ui.theme.XColor
import com.arielaviv.tictactoe.viewmodel.GameState
import com.arielaviv.tictactoe.viewmodel.GameViewModel
import com.arielaviv.tictactoe.viewmodel.Player

@Composable
fun GameScreen(
    viewModel: GameViewModel = viewModel()
) {
    val uiState = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Text(
            text = stringResource(R.string.subtitle),
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        GameBoard(
            board = uiState.board,
            onCellClick = { viewModel.onCellClick(it) },
            enabled = uiState.gameState == GameState.PLAYING
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = getStatusText(uiState.gameState, uiState.currentPlayer),
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = when (uiState.gameState) {
                GameState.X_WINS -> XColor
                GameState.O_WINS -> OColor
                else -> Color.Black
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.resetGame() },
            colors = ButtonDefaults.buttonColors(
                containerColor = ButtonColor
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(50.dp)
        ) {
            Text(
                text = stringResource(R.string.new_game),
                fontSize = 18.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun GameBoard(
    board: List<Player?>,
    onCellClick: (Int) -> Unit,
    enabled: Boolean
) {
    Column(
        modifier = Modifier
            .size(300.dp)
            .border(3.dp, GridColor, RoundedCornerShape(4.dp))
    ) {
        for (row in 0..2) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                for (col in 0..2) {
                    val index = row * 3 + col
                    GameCell(
                        player = board[index],
                        onClick = { if (enabled) onCellClick(index) },
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .border(1.dp, GridColor)
                    )
                }
            }
        }
    }
}

@Composable
fun GameCell(
    player: Player?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(BackgroundColor)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        when (player) {
            Player.X -> Text(
                text = "X",
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = XColor,
                textAlign = TextAlign.Center
            )
            Player.O -> Text(
                text = "O",
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = OColor,
                textAlign = TextAlign.Center
            )
            null -> {}
        }
    }
}

@Composable
private fun getStatusText(gameState: GameState, currentPlayer: Player): String {
    return when (gameState) {
        GameState.PLAYING -> {
            if (currentPlayer == Player.X) {
                stringResource(R.string.x_turn)
            } else {
                stringResource(R.string.o_turn)
            }
        }
        GameState.X_WINS -> stringResource(R.string.x_wins)
        GameState.O_WINS -> stringResource(R.string.o_wins)
        GameState.DRAW -> stringResource(R.string.draw)
    }
}
