package com.example.resepkita

import android.content.Intent
import android.os.Bundle
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.resepkita.adapter.RecipeAdapter
import com.example.resepkita.model.Recipe
import androidx.recyclerview.widget.GridLayoutManager


class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecipeAdapter
    private lateinit var recipeList: List<Recipe>
    private lateinit var filteredList: MutableList<Recipe>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        val searchView = findViewById<SearchView>(R.id.searchView)

        recipeList = mutableListOf(
            Recipe("Nasi Goreng", R.drawable.nasigoreng,
                "Nasi, telur, kecap, bawang putih, bawang merah, garam, minyak",
                "1. Panaskan minyak di wajan dengan api sedang.\n" +
                        "2. Tumis bawang putih dan bawang merah hingga harum.\n" +
                        "3. Masukkan telur dan orak-arik hingga matang.\n" +
                        "4. Tambahkan nasi putih ke dalam wajan.\n" +
                        "5. Aduk nasi hingga tercampur dengan telur.\n" +
                        "6. Tuangkan kecap manis secara merata.\n" +
                        "7. Tambahkan garam sesuai selera.\n" +
                        "8. Aduk kembali hingga semua bahan tercampur sempurna.\n" +
                        "9. Masak selama beberapa menit hingga nasi panas merata.\n" +
                        "10. Sajikan nasi goreng selagi hangat di piring."
            ),

            Recipe("Mie Goreng", R.drawable.miegoreng,
                "Mie, telur, sayur, kecap, bawang putih, garam, minyak",
                "1. Rebus mie hingga matang lalu tiriskan.\n" +
                        "2. Panaskan minyak di wajan.\n" +
                        "3. Tumis bawang putih hingga harum.\n" +
                        "4. Masukkan telur dan orak-arik hingga matang.\n" +
                        "5. Tambahkan sayuran seperti kol dan wortel.\n" +
                        "6. Masukkan mie yang sudah direbus.\n" +
                        "7. Tuangkan kecap manis secukupnya.\n" +
                        "8. Tambahkan garam sesuai selera.\n" +
                        "9. Aduk semua bahan hingga tercampur rata.\n" +
                        "10. Sajikan mie goreng dalam keadaan hangat."
            ),

            Recipe("Ayam Goreng", R.drawable.ayamgoreng,
                "Ayam, bawang putih, ketumbar, garam, minyak",
                "1. Cuci ayam hingga bersih dengan air mengalir.\n" +
                        "2. Haluskan bawang putih, ketumbar, dan garam.\n" +
                        "3. Lumuri ayam dengan bumbu halus secara merata.\n" +
                        "4. Diamkan ayam selama beberapa menit agar meresap.\n" +
                        "5. Panaskan minyak dalam jumlah cukup banyak.\n" +
                        "6. Masukkan ayam ke dalam minyak panas.\n" +
                        "7. Goreng ayam hingga berubah warna menjadi keemasan.\n" +
                        "8. Balik ayam agar matang merata di semua sisi.\n" +
                        "9. Angkat ayam dan tiriskan minyaknya.\n" +
                        "10. Sajikan ayam goreng selagi hangat."
            ),

            Recipe("Sate Ayam", R.drawable.sateayam,
                "Ayam, kecap, bawang putih, tusuk sate, bumbu kacang",
                "1. Potong ayam menjadi kecil-kecil.\n" +
                        "2. Tusukkan potongan ayam ke tusuk sate.\n" +
                        "3. Haluskan bawang putih sebagai bumbu.\n" +
                        "4. Lumuri ayam dengan bumbu dan kecap.\n" +
                        "5. Diamkan beberapa saat agar meresap.\n" +
                        "6. Panaskan panggangan.\n" +
                        "7. Panggang sate sambil dibolak-balik.\n" +
                        "8. Olesi sate dengan kecap selama memanggang.\n" +
                        "9. Panggang hingga matang dan sedikit gosong.\n" +
                        "10. Sajikan sate dengan bumbu kacang."
            ),

            Recipe("Bakso", R.drawable.bakso,
                "Daging, tepung, bawang putih, garam, mie, kuah",
                "1. Haluskan daging bersama bawang putih.\n" +
                        "2. Campurkan tepung dan garam ke dalam adonan.\n" +
                        "3. Aduk hingga adonan menjadi kenyal.\n" +
                        "4. Bentuk adonan menjadi bulatan.\n" +
                        "5. Rebus air hingga mendidih.\n" +
                        "6. Masukkan bulatan bakso ke dalam air.\n" +
                        "7. Masak hingga bakso mengapung.\n" +
                        "8. Angkat bakso dan tiriskan.\n" +
                        "9. Siapkan kuah dan mie dalam mangkuk.\n" +
                        "10. Sajikan bakso dengan kuah hangat."
            ),

            Recipe("Soto Ayam", R.drawable.sotoayam,
                "Ayam, kunyit, serai, daun salam, garam",
                "1. Rebus ayam hingga matang.\n" +
                        "2. Haluskan kunyit dan bawang putih.\n" +
                        "3. Tumis bumbu hingga harum.\n" +
                        "4. Masukkan serai dan daun salam.\n" +
                        "5. Tuangkan air rebusan ayam.\n" +
                        "6. Masukkan ayam yang sudah disuwir.\n" +
                        "7. Tambahkan garam sesuai selera.\n" +
                        "8. Masak hingga kuah mendidih.\n" +
                        "9. Siapkan pelengkap seperti telur dan soun.\n" +
                        "10. Sajikan soto ayam selagi hangat."
            ),

            Recipe("Rendang", R.drawable.rendang,
                "Daging, santan, cabai, bawang, serai",
                "1. Potong daging sesuai ukuran.\n" +
                        "2. Haluskan cabai dan bawang.\n" +
                        "3. Tumis bumbu hingga harum.\n" +
                        "4. Masukkan daging ke dalam wajan.\n" +
                        "5. Aduk hingga daging berubah warna.\n" +
                        "6. Tuangkan santan secara perlahan.\n" +
                        "7. Tambahkan serai ke dalam masakan.\n" +
                        "8. Masak dengan api kecil sambil diaduk.\n" +
                        "9. Masak hingga kuah mengental dan meresap.\n" +
                        "10. Sajikan rendang setelah matang sempurna."
            ),

            Recipe("Gado-Gado", R.drawable.gadogado,
                "Sayur, tahu, tempe, bumbu kacang",
                "1. Rebus sayuran seperti kangkung dan kacang panjang.\n" +
                        "2. Goreng tahu dan tempe hingga matang.\n" +
                        "3. Haluskan kacang tanah menjadi bumbu.\n" +
                        "4. Tambahkan gula dan garam ke bumbu.\n" +
                        "5. Tuangkan air hangat ke bumbu kacang.\n" +
                        "6. Aduk hingga menjadi saus kental.\n" +
                        "7. Susun sayur di atas piring.\n" +
                        "8. Tambahkan tahu dan tempe.\n" +
                        "9. Siram dengan bumbu kacang.\n" +
                        "10. Sajikan gado-gado siap dimakan."
            ),

            Recipe("Nasi Uduk", R.drawable.nasiuduk,
                "Nasi, santan, daun pandan, garam",
                "1. Cuci beras hingga bersih.\n" +
                        "2. Siapkan santan sebagai cairan.\n" +
                        "3. Tambahkan daun pandan ke santan.\n" +
                        "4. Masukkan beras ke dalam rice cooker.\n" +
                        "5. Tuangkan santan ke dalam beras.\n" +
                        "6. Tambahkan garam secukupnya.\n" +
                        "7. Aduk hingga merata.\n" +
                        "8. Masak hingga nasi matang.\n" +
                        "9. Aduk nasi agar tidak menggumpal.\n" +
                        "10. Sajikan nasi uduk dengan lauk."
            ),

            Recipe("Martabak Telur", R.drawable.martabaktelur,
                "Telur, daging, daun bawang, kulit lumpia",
                "1. Siapkan bahan isian seperti telur dan daging.\n" +
                        "2. Iris daun bawang tipis-tipis.\n" +
                        "3. Campurkan semua bahan isian.\n" +
                        "4. Tambahkan garam dan bumbu.\n" +
                        "5. Siapkan kulit lumpia di atas permukaan datar.\n" +
                        "6. Masukkan isian ke dalam kulit.\n" +
                        "7. Lipat kulit hingga menutup rapat.\n" +
                        "8. Panaskan minyak di wajan.\n" +
                        "9. Goreng martabak hingga kecoklatan.\n" +
                        "10. Angkat dan sajikan martabak telur hangat."
            )
        )

        filteredList = recipeList.toMutableList()

        adapter = RecipeAdapter(filteredList) { recipe ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("recipe", recipe.name)
            intent.putExtra("ingredients", recipe.ingredients)
            intent.putExtra("steps", recipe.steps)
            intent.putExtra("image", recipe.image)
            startActivity(intent)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter

        // SEARCH
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val query = newText ?: ""

                val filtered = recipeList.filter {
                    it.name.contains(query, ignoreCase = true) ||
                            it.ingredients.contains(query, ignoreCase = true)
                }

                adapter.updateList(filtered)
                return true
            }
        })
    }
}