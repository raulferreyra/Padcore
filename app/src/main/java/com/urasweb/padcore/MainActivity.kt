package com.urasweb.padcore

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.app.Activity
import android.app.AlertDialog

class MainActivity : Activity() {

    // Guardamos el estado para poder deshacer con el botón -
    private data class Estado(
        val pointsLeft: Int,
        val pointsRight: Int,
        val gamesLeft: Int,
        val gamesRight: Int,
        val setsLeft: Int,
        val setsRight: Int,
        val leftServes: Boolean
    )

    private val historial = ArrayDeque<Estado>()

    // 0=0, 1=15, 2=30, 3=40, 4=AD
    private var pointsLeft = 0
    private var pointsRight = 0
    private var gamesLeft = 0
    private var gamesRight = 0
    private var setsLeft = 0
    private var setsRight = 0
    private var leftServes = true

    private val pointNames = arrayOf("0", "15", "30", "40", "AD")

    private lateinit var tvPointsLeft: TextView
    private lateinit var tvPointsRight: TextView
    private lateinit var tvGamesLeft: TextView
    private lateinit var tvGamesRight: TextView
    private lateinit var tvSetsLeft: TextView
    private lateinit var tvSetsRight: TextView
    private lateinit var tvServeLeft: TextView
    private lateinit var tvServeRight: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvPointsLeft = findViewById(R.id.tvPointsLeft)
        tvPointsRight = findViewById(R.id.tvPointsRight)
        tvGamesLeft = findViewById(R.id.tvGamesLeft)
        tvGamesRight = findViewById(R.id.tvGamesRight)
        tvSetsLeft = findViewById(R.id.tvSetsLeft)
        tvSetsRight = findViewById(R.id.tvSetsRight)
        tvServeLeft = findViewById(R.id.tvServeLeft)
        tvServeRight = findViewById(R.id.tvServeRight)

        findViewById<Button>(R.id.btnPlusLeft).setOnClickListener { addPoint(isLeft = true) }
        findViewById<Button>(R.id.btnPlusRight).setOnClickListener { addPoint(isLeft = false) }

        // Los dos botones - son SOLO para corregir el último punto marcado
        findViewById<Button>(R.id.btnMinusLeft).setOnClickListener { undoLastPoint() }
        findViewById<Button>(R.id.btnMinusRight).setOnClickListener { undoLastPoint() }

        // Botón de reset para nuevo partido
        findViewById<Button>(R.id.btnReset).setOnClickListener { askWhoServes() }

        askWhoServes()
    }

    private fun askWhoServes() {
        AlertDialog.Builder(this)
            .setTitle("Nuevo Partido")
            .setMessage("¿Quién saca primero?")
            .setCancelable(false)
            .setNegativeButton("EQUIPO IZQUIERDA") { _, _ ->
                resetMatch()
                leftServes = true
                updateUI()
            }
            .setPositiveButton("EQUIPO DERECHA") { _, _ ->
                resetMatch()
                leftServes = false
                updateUI()
            }
            .show()
    }

    private fun resetMatch() {
        pointsLeft = 0
        pointsRight = 0
        gamesLeft = 0
        gamesRight = 0
        setsLeft = 0
        setsRight = 0
        historial.clear()
    }

    private fun saveState() {
        historial.addLast(
            Estado(pointsLeft, pointsRight, gamesLeft, gamesRight, setsLeft, setsRight, leftServes)
        )
    }

    private fun addPoint(isLeft: Boolean) {
        saveState()

        if (isLeft) {
            when {
                pointsRight == 4 -> pointsRight = 3 // Le quita la ventaja al rival, vuelve a 40-40
                pointsLeft == 3 && pointsRight == 3 -> pointsLeft = 4 // Ventaja Izquierda
                pointsLeft == 4 -> winGame(isLeft = true) // Gana game con Ventaja
                pointsLeft == 3 && pointsRight < 3 -> winGame(isLeft = true) // Gana game 40-15 / 40-30
                else -> pointsLeft++
            }
        } else {
            when {
                pointsLeft == 4 -> pointsLeft = 3
                pointsRight == 3 && pointsLeft == 3 -> pointsRight = 4
                pointsRight == 4 -> winGame(isLeft = false)
                pointsRight == 3 && pointsLeft < 3 -> winGame(isLeft = false)
                else -> pointsRight++
            }
        }
        updateUI()
    }

    // BOTÓN - : Deshace exactamente el último + que se marcó
    private fun undoLastPoint() {
        val ultimo = historial.removeLastOrNull() ?: return
        pointsLeft = ultimo.pointsLeft
        pointsRight = ultimo.pointsRight
        gamesLeft = ultimo.gamesLeft
        gamesRight = ultimo.gamesRight
        setsLeft = ultimo.setsLeft
        setsRight = ultimo.setsRight
        leftServes = ultimo.leftServes
        updateUI()
    }

    private fun winGame(isLeft: Boolean) {
        pointsLeft = 0
        pointsRight = 0
        if (isLeft) gamesLeft++ else gamesRight++

        // REGLA DE SAQUE AUTOMÁTICA: cambia de equipo cada game
        leftServes = !leftServes

        checkSet()
    }

    private fun checkSet() {
        // Set a 6 con diferencia de 2. En v1.0, si llegan a 6-6, gana el que llegue a 7.
        if ((gamesLeft >= 6 && gamesLeft - gamesRight >= 2) || gamesLeft == 7) {
            setsLeft++
            gamesLeft = 0
            gamesRight = 0
        }
        if ((gamesRight >= 6 && gamesRight - gamesLeft >= 2) || gamesRight == 7) {
            setsRight++
            gamesLeft = 0
            gamesRight = 0
        }
    }

    private fun updateUI() {
        tvPointsLeft.text = pointNames[pointsLeft]
        tvPointsRight.text = pointNames[pointsRight]
        tvGamesLeft.text = "GAMES: $gamesLeft"
        tvGamesRight.text = "GAMES: $gamesRight"
        tvSetsLeft.text = "SETS: $setsLeft"
        tvSetsRight.text = "SETS: $setsRight"

        // Indicador de quién saca ahora
        tvServeLeft.visibility = if (leftServes) TextView.VISIBLE else TextView.INVISIBLE
        tvServeRight.visibility = if (!leftServes) TextView.VISIBLE else TextView.INVISIBLE
    }
}