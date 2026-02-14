package com.tronix.mymemory

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.tronix.mymemory.models.BoardSize
import com.tronix.mymemory.utils.EXTRA_BOARD_SIZE

class LevelSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_selection)

        val btnEasy = findViewById<Button>(R.id.btnEasy)
        val btnMedium = findViewById<Button>(R.id.btnMedium)
        val btnHard = findViewById<Button>(R.id.btnHard)

        btnEasy.setOnClickListener {
            startGame(BoardSize.EASY)
        }
        btnMedium.setOnClickListener {
            startGame(BoardSize.MEDIUM)
        }
        btnHard.setOnClickListener {
            startGame(BoardSize.HARD)
        }
    }

    private fun startGame(boardSize: BoardSize) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra(EXTRA_BOARD_SIZE, boardSize)
        startActivity(intent)
    }
}
