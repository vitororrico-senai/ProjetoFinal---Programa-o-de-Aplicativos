package com.example.bibliotecadehogwarts.validacao;

import static org.junit.Assert.assertEquals;

import com.example.bibliotecadehogwarts.model.Livro;

import org.junit.Test;

//testes da regra de prazo de emprestimo (RF07).

public class RegrasEmprestimoTest {

    private final RegrasEmprestimo regras = new RegrasEmprestimo();

    // RF07
    @Test
    public void calcularPrazo_secaoRestrita_retorna3_RF07() {
        assertEquals(3, regras.calcularPrazoDias(Livro.SECAO_RESTRITA));
    }

    // RF07
    @Test
    public void calcularPrazo_secaoGeral_retorna14_RF07() {
        assertEquals(14, regras.calcularPrazoDias(Livro.SECAO_GERAL));
    }

    // RF07
    @Test
    public void calcularPrazo_secaoNula_retornaPadrao_RF07() {
        assertEquals(14, regras.calcularPrazoDias(null));
    }
}