package id.antasari.p2_helloworldapp_230104040056

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.google.android.material.button.MaterialButton

class LayoutPracticeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_layout_practice)

        // Ambil tombol btnGuide
        val btnGuide: MaterialButton = findViewById(R.id.btnGuide)

        // Set aksi klik
        btnGuide.setOnClickListener {
            // Intent ke WelcomeActivity (halaman 3)
            val intent = Intent(this, WelcomeActivity::class.java)
            startActivity(intent)
        }
    }
}
