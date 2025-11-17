package com.example.reserved

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import java.text.SimpleDateFormat // Necesario para formatear y parsear fechas

class HotelBookingActivity : AppCompatActivity() {

    private var guestCount = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hotel_booking)

        val btnCheckInDate = findViewById<Button>(R.id.btnCheckInDate)
        val btnCheckOutDate = findViewById<Button>(R.id.btnCheckOutDate)
        val btnDecreaseGuests = findViewById<Button>(R.id.btnDecreaseGuests)
        val btnIncreaseGuests = findViewById<Button>(R.id.btnIncreaseGuests)
        val tvGuestCount = findViewById<TextView>(R.id.tvGuestCount)
        val btnConfirmBooking = findViewById<Button>(R.id.btnConfirmBooking)

        // Inicializar el contador de huéspedes
        tvGuestCount.text = "$guestCount Huésped${if(guestCount > 1) "es" else ""}"


        // Selector de Fecha de Entrada
        btnCheckInDate.setOnClickListener {
            // Llama a la función para el check-in, permitiendo solo el día de hoy o futuro
            mostrarSelectorFecha(
                isCheckIn = true,
                onFechaSeleccionada = { fecha ->
                    btnCheckInDate.text = fecha
                }
            )
        }

        // Selector de Fecha de Salida
        btnCheckOutDate.setOnClickListener {
            val checkInDateStr = btnCheckInDate.text.toString()

            if (checkInDateStr.contains("Seleccionar")) {
                Toast.makeText(this, "Primero selecciona la fecha de entrada", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Llama a la función para el check-out, asegurándose de que sea posterior al check-in
            mostrarSelectorFecha(
                isCheckIn = false,
                checkInDateString = checkInDateStr,
                onFechaSeleccionada = { fecha ->
                    btnCheckOutDate.text = fecha
                }
            )
        }

        // Disminuir Huéspedes
        btnDecreaseGuests.setOnClickListener {
            if (guestCount > 1) {
                guestCount--
                tvGuestCount.text = "$guestCount Huésped${if(guestCount > 1) "es" else ""}"
            }
        }

        // Aumentar Huéspedes
        btnIncreaseGuests.setOnClickListener {
            if (guestCount < 10) {
                guestCount++
                tvGuestCount.text = "$guestCount Huéspedes"
            }
        }

        // Confirmar Reserva
        btnConfirmBooking.setOnClickListener {
            val checkIn = btnCheckInDate.text.toString()
            val checkOut = btnCheckOutDate.text.toString()

            if (checkIn.contains("Seleccionar") || checkOut.contains("Seleccionar")) {
                Toast.makeText(this, "Por favor selecciona **ambas** fechas", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Reserva confirmada para $guestCount huésped(es)", Toast.LENGTH_LONG).show()
            }
        }
    }

    /**
     * Muestra el selector de fecha con validaciones específicas para check-in y check-out.
     * @param isCheckIn True si se selecciona la fecha de check-in, False para check-out.
     * @param checkInDateString Fecha de check-in seleccionada (solo necesaria si isCheckIn es False).
     * @param onFechaSeleccionada Función lambda para manejar la fecha seleccionada.
     */
    private fun mostrarSelectorFecha(
        isCheckIn: Boolean,
        checkInDateString: String? = null,
        onFechaSeleccionada: (String) -> Unit
    ) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                val fecha = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                onFechaSeleccionada(fecha)
            },
            year, month, day
        )

        // --- Lógica de Validación de Fechas ---

        val datePicker = datePickerDialog.datePicker

        if (isCheckIn) {
            // **Validación para Check-In:**
            // Solo puede ingresar el día de **hoy o futuro**.
            // Se establece la fecha mínima (MinDate) al inicio del día de hoy.
            datePicker.minDate = calendar.timeInMillis
        } else {
            // **Validación para Check-Out:**
            // La fecha de salida no puede ser antes del día de **mañana** (o el día siguiente al check-in).

            if (checkInDateString != null) {
                val dateFormat = SimpleDateFormat("d/M/yyyy", Locale.getDefault())
                try {
                    val checkInDate = dateFormat.parse(checkInDateString)
                    val checkInCalendar = Calendar.getInstance()
                    if (checkInDate != null) {
                        checkInCalendar.time = checkInDate
                        // Suma un día a la fecha de check-in para obtener la fecha mínima de check-out (mañana)
                        checkInCalendar.add(Calendar.DAY_OF_MONTH, 1)

                        // Establece la fecha mínima (MinDate) para el check-out
                        datePicker.minDate = checkInCalendar.timeInMillis
                    }
                } catch (e: Exception) {
                    Toast.makeText(this, "Error al procesar la fecha de entrada", Toast.LENGTH_SHORT).show()
                    e.printStackTrace()
                    return // Sale de la función si hay un error de parseo
                }
            } else {
                // Esto no debería pasar si se valida antes de llamar la función, pero como fallback:
                Toast.makeText(this, "Error: Fecha de entrada no disponible", Toast.LENGTH_SHORT).show()
                return
            }
        }

        // --- Fin de Lógica de Validación de Fechas ---

        datePickerDialog.show()
    }
}