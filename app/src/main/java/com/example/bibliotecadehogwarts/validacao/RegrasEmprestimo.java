package com.example.bibliotecadehogwarts.validacao;

import com.example.bibliotecadehogwarts.model.Livro;

public class RegrasEmprestimo {
    public static final int PRAZO_SECAO_RESTRITA = 3;

    public static final int PRAZO_PADRAO = 14;

  //calculo de dias para aluguel de livro
    public int calcularPrazoDias(String secao) {
        if (Livro.SECAO_RESTRITA.equals(secao)) {
            return PRAZO_SECAO_RESTRITA;
        }
        return PRAZO_PADRAO;
    }
}
