package com.example.bibliotecadehogwarts.validacao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.bibliotecadehogwarts.model.Livro;

import org.junit.Before;
import org.junit.Test;

//testes das regras de validacao (RF06)
public class LivroValidatorTest {

    private LivroValidator validator;

    @Before
    public void preparar() {
        validator = new LivroValidator();
    }

    private Livro criarLivroValido() {
        return new Livro("Mil Ervas e Fungos Mágicos", "Phyllida Spore", 1950, Livro.SECAO_HERBOLOGIA);
    }
    // RF06
    @Test
    public void validar_livroValido_naoLancaExcecao_RF06() throws DadosInvalidosException {
        validator.validar(criarLivroValido());
    }

    // RF06
    @Test
    public void validar_tituloVazio_lancaExcecao_RF06() {
        Livro livro = criarLivroValido();
        livro.setTitulo("   ");

        DadosInvalidosException erro = assertThrows(DadosInvalidosException.class,
                () -> validator.validar(livro));

        assertEquals(DadosInvalidosException.CAMPO_TITULO, erro.getCampo());
    }

    // RF06
    @Test
    public void validar_autorNulo_lancaExcecao_RF06() {
        Livro livro = criarLivroValido();
        livro.setAutor(null);

        DadosInvalidosException erro = assertThrows(DadosInvalidosException.class,
                () -> validator.validar(livro));

        assertEquals(DadosInvalidosException.CAMPO_AUTOR, erro.getCampo());
    }

    // RF06
    @Test
    public void validar_anoFuturo_lancaExcecao_RF06() {
        Livro livro = criarLivroValido();
        livro.setAno(3000);

        DadosInvalidosException erro = assertThrows(DadosInvalidosException.class,
                () -> validator.validar(livro));

        assertEquals(DadosInvalidosException.CAMPO_ANO, erro.getCampo());
    }

    // RF06
    @Test
    public void validar_secaoInexistente_lancaExcecao_RF06() {
        Livro livro = criarLivroValido();
        livro.setSecao("Quadribol");

        DadosInvalidosException erro = assertThrows(DadosInvalidosException.class,
                () -> validator.validar(livro));

        assertEquals(DadosInvalidosException.CAMPO_SECAO, erro.getCampo());
    }
}