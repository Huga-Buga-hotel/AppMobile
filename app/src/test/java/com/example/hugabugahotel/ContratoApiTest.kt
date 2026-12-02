package com.example.hugabugahotel

import com.example.hugabugahotel.data.model.AlterarDatasResponse
import com.example.hugabugahotel.data.model.CavernasFiltrosResponse
import com.example.hugabugahotel.data.model.SessaoDoDia
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Contrato com o backend: os JSONs em src/test/resources/api foram copiados de respostas reais da API
 * (perfil dev, dados da V2). Se um DTO divergir do record do backend, o parse quebra ou deixa campo nulo.
 */
class ContratoApiTest {

    private val gson = Gson() // o mesmo conversor do Retrofit (GsonConverterFactory.create())

    private fun json(nome: String): String =
        requireNotNull(javaClass.classLoader?.getResource("api/$nome")) { "fixture $nome não encontrada" }.readText()

    @Test
    fun filtrosDasCavernas_categoriasVemComValorEQuantidade() {
        val r = gson.fromJson(json("cavernas-filtros.json"), CavernasFiltrosResponse::class.java)
        assertEquals(listOf("FAMILIA", "CASAL", "AMIGOS", "GRUPO"), r.categorias.map { it.valor })
        assertEquals(5L, r.categorias.sumOf { it.quantidade })
        assertEquals(39000L, r.precoMinCentavos)
        assertEquals("14:00", r.horarioCheckIn)
        assertTrue(r.ordens.contains("menor_preco"))
    }

    @Test
    fun sessoesDoDia_trazemSessaoIdEAtividade() {
        val tipo = object : TypeToken<List<SessaoDoDia>>() {}.type
        val r: List<SessaoDoDia> = gson.fromJson(json("atividades-sessoes-do-dia.json"), tipo)
        assertTrue(r.isNotEmpty())
        r.forEach {
            assertNotNull("sessaoId", it.sessaoId)
            assertNotNull("atividade", it.atividade)
            assertTrue(it.vagasTotais > 0)
        }
    }

    @Test
    fun alterarDatas_trazAReservaEADiferenca() {
        val r = gson.fromJson(json("reserva-alterar-datas.json"), AlterarDatasResponse::class.java)
        assertNotNull(r.reserva.codigo)
        assertEquals("CONFIRMADA", r.reserva.status)
        assertEquals(3, r.reserva.noites)
        assertEquals(58500L, r.diferencaCentavos)
    }
}
