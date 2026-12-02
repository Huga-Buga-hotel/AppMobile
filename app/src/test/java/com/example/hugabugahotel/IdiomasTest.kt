package com.example.hugabugahotel

import com.example.hugabugahotel.util.Idiomas
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Conversão entre o idioma do app (pt/en) e o do perfil na API (pt-BR/en/es). */
class IdiomasTest {

    @Test
    fun idiomaDoPerfilViraIdiomaDoApp() {
        assertEquals("pt", Idiomas.doPerfil("pt-BR"))
        assertEquals("en", Idiomas.doPerfil("en"))
    }

    @Test
    fun espanholEDesconhecidoMantemOIdiomaAtual() {
        assertNull(Idiomas.doPerfil("es"))
        assertNull(Idiomas.doPerfil(null))
        assertNull(Idiomas.doPerfil("cave")) // o antigo idioma das cavernas nunca volta pelo perfil
    }

    @Test
    fun idiomaDoAppViraValorAceitoPelaApi() {
        // a API só aceita pt-BR, en ou es (PreferenciasReq)
        assertEquals("pt-BR", Idiomas.paraPerfil("pt"))
        assertEquals("en", Idiomas.paraPerfil("en"))
    }
}
