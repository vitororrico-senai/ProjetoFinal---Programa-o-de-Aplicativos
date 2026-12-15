package com.example.bibliotecadehogwarts.model;

public class Livro {
    public static final String SECAO_GERAL = "Geral";
    public static final String SECAO_POCOES = "Poções";
    public static final String SECAO_FEITICOS = "Feitiços";
    public static final String SECAO_HERBOLOGIA = "Herbologia";
    public static final String SECAO_RESTRITA = "Seção Restrita";

    public static final String[] SECOES = {
            SECAO_GERAL,
            SECAO_POCOES,
            SECAO_FEITICOS,
            SECAO_HERBOLOGIA,
            SECAO_RESTRITA
    };

    private long id;
    private String titulo;
    private String autor;
    private int ano;
    private String secao;

    //Construtor vazio
    public Livro() {
    }

    //Construtor para cadastro
    public Livro(String titulo, String autor, int ano, String secao) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.secao = secao;
    }

    //Construtor completo
    public Livro(long id, String titulo, String autor, int ano, String secao) {
        this(titulo, autor, ano, secao);
        this.id = id;
    }

        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public String getAutor() {
            return autor;
        }

        public void setAutor(String autor) {
            this.autor = autor;
        }

        public int getAno() {
            return ano;
        }

        public void setAno(int ano) {
            this.ano = ano;
        }

        public String getSecao() {
            return secao;
        }

        public void setSecao(String secao) {
            this.secao = secao;
        }

        //Texto
        @Override
        public String toString() {
            return titulo + " (" + autor + ", " + ano + ") [" + secao + "]";
        }

    }
