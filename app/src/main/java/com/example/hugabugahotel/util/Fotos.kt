package com.example.hugabugahotel.util

import android.view.View
import android.widget.ImageView
import coil.load
import com.example.hugabugahotel.data.api.ApiClient

/** Fotos fixas do hotel, servidas pela API (as mesmas do site). */
object FotosHotel {
    const val ENTRADA = "/fotos/hotel/entrada.jpg"
    const val BANQUETE_SALAO = "/fotos/hotel/banquete-salao.jpg"
}

/**
 * Carrega uma foto da API (caminho relativo ou URL completa) recortada nos cantos da moldura.
 * O placeholder fica visível enquanto a foto não chega, se ela falhar ou se não existir.
 */
fun ImageView.carregarFoto(caminho: String?, placeholder: View?) {
    (parent as? View)?.clipToOutline = true // os cantos vêm do bg_photo_placeholder da moldura
    placeholder?.visibility = View.VISIBLE
    // data nulo também passa pelo load: cancela o pedido anterior de um card reciclado e limpa a foto
    load(ApiClient.urlArquivo(caminho)) {
        crossfade(true)
        listener(
            onSuccess = { _, _ -> placeholder?.visibility = View.GONE },
            onError = { _, _ -> placeholder?.visibility = View.VISIBLE }
        )
    }
}
