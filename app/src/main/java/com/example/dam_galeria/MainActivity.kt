package com.example.dam_galeria

import android.app.Dialog
import android.os.Bundle
import android.view.ViewGroup
import android.view.Window
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.dam_galeria.databinding.ActivityMainBinding
import com.example.dam_galeria.databinding.DialogImagenBinding
import com.squareup.picasso.Picasso

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: FotoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Lista de 12 imágenes únicas y de alta calidad
        val listaFotos = listOf(
            "https://www.trecebits.com/wp-content/uploads/2019/03/google-fondo-blanco.webp", // Google logo
            "https://lluviadigital.com/wp-content/uploads/2023/09/amazon.webp", // Amazon logo
            "https://assets.nintendo.com/image/upload/q_auto/f_auto/store/software/switch/70010000012332/ac4d1fc9824876ce756406f0525d50c57ded4b2a666f6dfe40a6ac5c3563fad9", // SMASH
            "https://i.pinimg.com/736x/17/0d/de/170dde5e545fe9323790cb6a34b8ee8a.jpg", // Kirby caguama
            "https://fortnite.gg/img/items/18653/bg.jpg?3", // Brunionomars
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRiPAvXSUy3iwx8d-opd8BVYBH8NyF8JIVBCg&s", // La chona
            "https://static.wikia.nocookie.net/ssb/images/c/cb/Luigi_-_Super_Smash_Bros._Ultimate.png/revision/latest/thumbnail/width/360/height/450?cb=20180612204957", // Luigi
            "https://lachispa.mx/wp-content/uploads/2025/03/imagen_2025-03-18_113352241.png", // bad bunny
            "https://www.lolvvv.com/_next/image?url=https%3A%2F%2Fddragon.leagueoflegends.com%2Fcdn%2Fimg%2Fchampion%2Fsplash%2FNocturne_16.jpg&w=1200&q=75", // Nocturnecito
            "https://thumbs.dreamstime.com/b/emoticon-del-silencio-15882081.jpg", // Shhh
            "https://wallpapers.com/images/hd/vegeta-ultra-ego-9j67pjfmy725hdtu.jpg", // Nature/Desert
            "https://i.pinimg.com/736x/cf/84/1d/cf841d65af8536229bb16a5b8383c7df.jpg"  // Snoopy caguama
        )

        binding.recyclerFotos.layoutManager = GridLayoutManager(this, 3)
        adapter = FotoAdapter(listaFotos) { url ->
            mostrarImagen(url)
        }
        binding.recyclerFotos.adapter = adapter
    }

    private fun mostrarImagen(url: String) {
        val dialogBinding = DialogImagenBinding.inflate(layoutInflater)
        
        val dialog = Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(dialogBinding.root)
        dialog.setCancelable(true)

        dialogBinding.btnCerrar.setOnClickListener {
            dialog.dismiss()
        }

        Picasso.get()
            .load(url)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .into(dialogBinding.imgGrande)

        dialog.show()
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
    }
}
