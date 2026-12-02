package com.example.hugabugahotel

import com.example.hugabugahotel.util.Urls
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Fotos da API chegam com caminho relativo à raiz do servidor: o Coil precisa da URL completa. */
class UrlsTest {

    private val raiz = "http://10.0.2.2:8080" // ApiClient.getServerRoot() no debug

    @Test
    fun caminhoRelativoViraUrlNoServidor() {
        assertEquals("http://10.0.2.2:8080/fotos/cavernas/toca-do-mamute/1.jpg",
            Urls.arquivo(raiz, "/fotos/cavernas/toca-do-mamute/1.jpg"))
        assertEquals("http://10.0.2.2:8080/api/v1/arquivos/relatos/a.jpg",
            Urls.arquivo("$raiz/", "/api/v1/arquivos/relatos/a.jpg"))
        assertEquals("http://10.0.2.2:8080/fotos/x.jpg", Urls.arquivo(raiz, "fotos/x.jpg"))
    }

    @Test
    fun urlAbsolutaPassaDiretoEVazioViraNull() {
        assertEquals("https://cdn.exemplo.com/a.jpg", Urls.arquivo(raiz, "https://cdn.exemplo.com/a.jpg"))
        assertNull(Urls.arquivo(raiz, null))
        assertNull(Urls.arquivo(raiz, " "))
    }
}
