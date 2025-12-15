package com.example.applifecircle

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.animation.AlphaAnimation
import android.widget.Button
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity
 * ------------
 * Aquesta Activity mostra de manera visual i interactiva
 * el cicle de vida d'una Activity en Android.
 *
 * Cada mètode del cicle (onCreate, onStart, onResume...)
 * actualitza:
 *   - Un TextView amb l'estat actual
 *   - Un registre històric en pantalla
 *   - Un Toast
 *   - Un missatge al Logcat
 *
 * A més, canvia el color del text i mostra una animació
 * per fer-ho més atractiu i didàctic per a l'alumnat.
 */
class MainActivity : AppCompatActivity() {

    // TAG per identificar els missatges al Logcat
    private val TAG = "LIFECYCLE-PRO"

    // Vistes de la interfície
    private lateinit var txtState: TextView   // Mostra l'estat actual
    private lateinit var txtLog: TextView     // Historial de tots els estats
    private lateinit var scrollView: ScrollView
    private lateinit var btnExit: Button      // Botó per tancar l'app

    // Comptador de vegades que s'executa onResume()
    private var resumeCount = 0

    /**
     * onCreate()
     * ----------
     * - S'executa quan la Activity es crea per primera vegada.
     * - Ideal per inicialitzar vistes, variables i listeners.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enllacem les vistes amb els seus IDs del layout XML
        txtState = findViewById(R.id.txtState)
        txtLog = findViewById(R.id.txtLog)
        scrollView = findViewById(R.id.scrollView)
        btnExit = findViewById(R.id.btnExit)

        // Mostrem estat inicial
        logEvent("onCreate() — Activitat creada")
        colorState(Color.parseColor("#2196F3")) // Blau

        // Tancar l'aplicació completament
        btnExit.setOnClickListener {
            finishAffinity() // Elimina tota la pila d'Activities
        }
    }

    /**
     * onStart()
     * ----------
     * - La Activity es fa visible a l'usuari, però encara no és interactiva.
     */
    override fun onStart() {
        super.onStart()
        logEvent("onStart() — Visible")
        colorState(Color.parseColor("#4CAF50")) // Verd
    }

    /**
     * onResume()
     * ----------
     * - La Activity es torna interactiva amb l'usuari.
     * - Aquí sumem cada vegada que l'usuari torna a la pantalla.
     */
    override fun onResume() {
        super.onResume()
        resumeCount++
        logEvent("onResume() — Interactiva ($resumeCount vegades)")
        colorState(Color.parseColor("#FF9800")) // Taronja
    }

    /**
     * onPause()
     * ----------
     * - S'executa quan una altra Activity està a punt de prendre el focus.
     */
    override fun onPause() {
        super.onPause()
        logEvent("onPause() — Pausa imminent")
        colorState(Color.parseColor("#FFC107")) // Groc
    }

    /**
     * onStop()
     * ----------
     * - La Activity ja no és visible.
     */
    override fun onStop() {
        super.onStop()
        logEvent("onStop() — Amagada")
        colorState(Color.parseColor("#9C27B0")) // Lila
    }

    /**
     * onRestart()
     * ----------
     * - S'executa quan la Activity torna després d'haver estat aturada.
     */
    override fun onRestart() {
        super.onRestart()
        logEvent("onRestart() — Tornant")
        colorState(Color.parseColor("#673AB7")) // Morat
    }

    /**
     * onDestroy()
     * ----------
     * - S'executa quan la Activity es destrueix completament.
     */
    override fun onDestroy() {
        super.onDestroy()
        logEvent("onDestroy() — Es destrueix")
        colorState(Color.RED)
    }

    // ======================================================
    // FUNCIONS AUXILIARS
    // ======================================================

    /**
     * logEvent(text)
     * -----------------------------------
     * Aquesta funció centralitza tot el que fem
     * cada vegada que hi ha un canvi d'estat:
     *   - Toast
     *   - Logcat
     *   - Actualitzar text principal
     *   - Escriure a l'historial
     *   - Auto-scroll
     *   - Animació
     */
    private fun logEvent(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
        Log.d(TAG, text)

        // Actualitzem el text principal
        txtState.text = text

        // Afegim el text al log visual
        txtLog.append("$text\n")

        // Fem scroll automàtic cap al final
        scrollView.post {
            scrollView.fullScroll(ScrollView.FOCUS_DOWN)
        }

        // Animació de transició (fade-in)
        animateState()
    }

    /**
     * animateState()
     * -----------------------------------
     * Aplica una animació de transparència al text
     * perquè cada canvi sigui visualment atractiu.
     */
    private fun animateState() {
        val anim = AlphaAnimation(0f, 1f)
        anim.duration = 400 // 0.4 segons
        txtState.startAnimation(anim)
    }

    /**
     * colorState(color)
     * -----------------------------------
     * Canvia el color del text segons l'estat del cicle de vida.
     */
    private fun colorState(color: Int) {
        txtState.setTextColor(color)
    }
}
