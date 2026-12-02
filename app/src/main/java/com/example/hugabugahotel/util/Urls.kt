package com.example.hugabugahotel.util

/**
 * A API devolve as fotos com caminho relativo à raiz do servidor ("/fotos/cavernas/x/1.jpg",
 * "/api/v1/arquivos/relatos/y.jpg"). O Coil precisa da URL completa: aqui ela é montada a partir da raiz
 * (ex.: http://10.0.2.2:8080). URL absoluta passa como está; vazio vira null (a tela mostra o placeholder).
 */
object Urls {
    fun arquivo(raizServidor: String, caminho: String?): String? {
        if (caminho.isNullOrBlank()) return null
        if (caminho.startsWith("http://") || caminho.startsWith("https://")) return caminho
        val raiz = raizServidor.trimEnd('/')
        return if (caminho.startsWith("/")) raiz + caminho else "$raiz/$caminho"
    }
}
