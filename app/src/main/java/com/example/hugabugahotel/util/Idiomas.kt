package com.example.hugabugahotel.util

/**
 * Conversão entre o idioma do app ("pt" ou "en", ver SessionManager.getLanguage) e o do perfil na API
 * (/me/preferencias: "pt-BR", "en" ou "es"). O app não tem espanhol: nesse caso fica o idioma atual.
 */
object Idiomas {

    /** Idioma do perfil -> idioma do app, ou null se o app não tem esse idioma. */
    fun doPerfil(idiomaApi: String?): String? = when (idiomaApi) {
        "en" -> "en"
        "pt-BR" -> "pt"
        else -> null
    }

    /** Idioma do app -> valor salvo no perfil. */
    fun paraPerfil(idiomaApp: String): String = if (idiomaApp == "en") "en" else "pt-BR"
}
