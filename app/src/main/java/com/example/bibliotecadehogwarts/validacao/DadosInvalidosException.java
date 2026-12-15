package com.example.bibliotecadehogwarts.validacao;

public class DadosInvalidosException extends Exception {
        public static final String CAMPO_TITULO = "titulo";
        public static final String CAMPO_AUTOR = "autor";
        public static final String CAMPO_ANO = "ano";
        public static final String CAMPO_SECAO = "secao";

        private final String campo;

        //cria a excecao do erro
        public DadosInvalidosException(String campo, String mensagem) {
            super(mensagem);
            this.campo = campo;
        }

        //informa erro e campo invalido
        public String getCampo() {
            return campo;
        }
}
