package com.paradiseview.hotel.utils

import android.content.ContentValues
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

object PdfGenerator {

    fun generateBookingPdf(
        context: Context,
        bookingId: String,
        hotelName: String,
        guestName: String,
        checkIn: String,
        checkOut: String,
        price: Int
    ) {
        try {
            val pdfDocument = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            val canvas: Canvas = page.canvas

            val paintTitle = Paint().apply {
                color = Color.parseColor("#7D6B4A")
                textSize = 28f
                isFakeBoldText = true
            }
            val paintBody = Paint().apply {
                color = Color.parseColor("#1A1A1A")
                textSize = 18f
            }
            val paintLabel = Paint().apply {
                color = Color.parseColor("#888888")
                textSize = 14f
            }
            val paintLine = Paint().apply {
                color = Color.parseColor("#EEEEEE")
                strokeWidth = 1f
            }

            // Title
            canvas.drawText("PARADISE VIEW", 50f, 60f, paintTitle)
            canvas.drawText("Booking Confirmation", 50f, 90f, paintLabel)
            canvas.drawLine(50f, 110f, 545f, 110f, paintLine)

            // Details
            var y = 150f
            fun drawField(label: String, value: String) {
                canvas.drawText(label, 50f, y, paintLabel)
                y += 22f
                canvas.drawText(value, 50f, y, paintBody)
                y += 35f
            }

            drawField("Booking ID", bookingId)
            drawField("Hotel / Room", hotelName)
            drawField("Guest Name", guestName)
            drawField("Check-In Date", checkIn)
            drawField("Check-Out Date", checkOut)
            drawField("Total Amount", "₹$price")
            drawField("Status", "CONFIRMED ✓")

            canvas.drawLine(50f, y, 545f, y, paintLine)
            y += 30f
            canvas.drawText("Thank you for choosing Paradise View!", 50f, y, paintLabel)

            pdfDocument.finishPage(page)

            // Save PDF
            val fileName = "booking_${bookingId}.pdf"
            val outputStream: OutputStream?

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val contentValues = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "application/pdf")
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                }
                val uri = context.contentResolver.insert(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues
                )
                outputStream = uri?.let { context.contentResolver.openOutputStream(it) }
            } else {
                val downloadsDir =
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                val file = File(downloadsDir, fileName)
                outputStream = FileOutputStream(file)
            }

            outputStream?.use { pdfDocument.writeTo(it) }
            pdfDocument.close()

            Toast.makeText(context, "PDF saved to Downloads: $fileName", Toast.LENGTH_LONG).show()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error generating PDF: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
