package com.example.bibliotecadehogwarts.validacao;
import com.example.bibliotecadehogwarts.model.Livro;

import java.util.Arrays;
import java.util.Calendar;

public class LivroValidator {
    public static final int ANO_MINIMO = 1000;

    //validacao de dados dos livros
    public void validar(Livro livro) throws DadosInvalidosException {
        if (livro == null) {
            throw new DadosInvalidosException(DadosInvalidosException.CAMPO_TITULO,
                    "Nenhum livro informado.");
        }
        if (textoVazio(livro.getTitulo())) {
            throw new DadosInvalidosException(DadosInvalidosException.CAMPO_TITULO,
                    "Informe o título do livro.");
        }
        if (textoVazio(livro.getAutor())) {
            throw new DadosInvalidosException(DadosInvalidosException.CAMPO_AUTOR,
                    "Informe o autor do livro.");
        }
        int anoAtual = Calendar.getInstance().get(Calendar.YEAR);
        if (livro.getAno() < ANO_MINIMO || livro.getAno() > anoAtual) {
            throw new DadosInvalidosException(DadosInvalidosException.CAMPO_ANO,
                    "O ano deve estar entre " + ANO_MINIMO + " e " + anoAtual + ".");
        }
        if (!Arrays.asList(Livro.SECOES).contains(livro.getSecao())) {
            throw new DadosInvalidosException(DadosInvalidosException.CAMPO_SECAO,
                    "Escolha uma seção válida.");
        }
    }

    //verificador de textos
    private boolean textoVazio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
