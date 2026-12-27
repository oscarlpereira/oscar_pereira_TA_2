package com.android.evaluacion1

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.core.view.ViewCompat
import androidx.core.widget.doAfterTextChanged
import androidx.core.view.WindowInsetsCompat
import java.util.Locale
import java.text.NumberFormat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
        val pastelChoclo = ItemMenu("Pastel de Choclo", 12000)
        val cazuela = ItemMenu("Cazuela", 10000)

        val switchPropina = findViewById<SwitchCompat>(R.id.switchPropina)
        val etPastel = findViewById<EditText>(R.id.etCantPastel)
        val etCazuela = findViewById<EditText>(R.id.etCantCazuela)
        val ettotalComida = findViewById<TextView>(R.id.ettotalComida)
        val montoPastel = findViewById<TextView>(R.id.etTotal1)
        val montoCazuela = findViewById<TextView>(R.id.tvTotal2)
        val tvTotalPropina = findViewById<TextView>(R.id.tvTotalPropina)
        val tvTotales = findViewById<TextView>(R.id.tvTotales)

        fun actualizarTotales() {
            val cantidadPastel = etPastel.text.toString().toIntOrNull() ?: 0
            val cantidadCazuela = etCazuela.text.toString().toIntOrNull() ?: 0

            val cuenta = CuentaMesa(1)
            cuenta.aceptaPropina = switchPropina.isChecked
            cuenta.agregarItem(pastelChoclo, cantidadPastel)
            cuenta.agregarItem(cazuela, cantidadCazuela)
            fun formatear (monto:Int): String {
                val formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))
                formato.maximumFractionDigits = 0  // el peso chileno no usa decimales
                return formato.format(monto)
            }
            montoPastel.text = formatear(ItemMesa(pastelChoclo, cantidadPastel).calcularSubtotal())
            montoCazuela.text = formatear(ItemMesa(cazuela, cantidadCazuela).calcularSubtotal())
            ettotalComida.text = formatear(cuenta.calcularTotalSinPropina())
            tvTotalPropina.text = formatear(cuenta.calcularPropina())
            tvTotales.text = formatear(cuenta.calcularTotalConPropina())
        }

        etPastel.doAfterTextChanged { actualizarTotales() }
        etCazuela.doAfterTextChanged { actualizarTotales() }
        switchPropina.setOnCheckedChangeListener { _, _ -> actualizarTotales() }
    }
}