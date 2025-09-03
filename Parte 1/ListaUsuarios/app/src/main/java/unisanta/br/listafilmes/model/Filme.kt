package unisanta.br.listafilmes.model

data class Filme(val titulo: String = "", val diretor: String = "")
interface FilmeDao {
    fun adicionarFilme(filme: Filme)
    fun obterFilmes(): List<Filme>
}
class FilmeDaoImpl : FilmeDao {
    companion object {
        private val filmes = mutableListOf<Filme>()
    }
    override fun adicionarFilme(filme: Filme) {
        Companion.filmes.add(filme)
    }
    override fun obterFilmes(): List<Filme> {
        return Companion.filmes
    }
}
