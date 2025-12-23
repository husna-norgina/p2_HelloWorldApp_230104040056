package id.antasari.p2_helloworldapp_230104040056

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan button
        val btnOpen = findViewById<Button>(R.id.btnOpenLayoutPractice)

        // Aksi klik
        btnOpen.setOnClickListener {
            val intent = Intent(this, LayoutPracticeActivity::class.java)
            startActivity(intent)
        }
    }
}