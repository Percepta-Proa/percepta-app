package com.example.front_proa_percepta.UtilsTest

import com.example.front_proa_percepta.data.utils.Ofensiva
import com.example.front_proa_percepta.data.utils.calcularOfensiva
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class CalculoOfensivaTest {

    private val dia1 = LocalDate.of(2026, 11, 1)
    private val dia2 = dia1.plusDays(1)
    private val dia3 = dia1.plusDays(2)
    private val dia4 = dia1.plusDays(3)

    @Test
    fun `calcula a sequencia atual a partir do primeiro e ultimo dia`() {
        val resultado = calcularOfensiva(
            maior = 2,
            primeiroDiaSequencia = dia1,
            ultimoDiaSequencia = dia3,
            hoje = dia4
        )

        assertEquals(Ofensiva(atual = 3, maior = 3), resultado)
    }

    @Test
    fun `retorna zero quando nao existe atividade no dia anterior`() {
        val resultado = calcularOfensiva(
            maior = 3,
            primeiroDiaSequencia = dia1,
            ultimoDiaSequencia = dia2,
            hoje = dia4
        )

        assertEquals(Ofensiva(atual = 0, maior = 3), resultado)
    }

    @Test
    fun `retorna zero para uma sequencia com inicio depois do fim`() {
        val resultado = calcularOfensiva(
            maior = 4,
            primeiroDiaSequencia = dia3,
            ultimoDiaSequencia = dia1,
            hoje = dia2
        )

        assertEquals(Ofensiva(atual = 0, maior = 4), resultado)
    }
}
