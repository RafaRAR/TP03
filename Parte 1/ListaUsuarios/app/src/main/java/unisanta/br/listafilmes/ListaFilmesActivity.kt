package unisanta.br.listafilmes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import unisanta.br.listafilmes.model.FilmeDaoImpl

class ListaFilmesActivity : AppCompatActivity() {
    private val filmeDao = FilmeDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_filmes)
        val recyclerViewFilmes = findViewById<RecyclerView>(R.id.recyclerView_filmes)
        val filmes = filmeDao.obterFilmes()
        recyclerViewFilmes.layoutManager = LinearLayoutManager(this)
        recyclerViewFilmes.adapter = FilmeAdapter(filmes)
    }
}