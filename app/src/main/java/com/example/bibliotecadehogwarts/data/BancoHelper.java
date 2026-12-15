package com.example.bibliotecadehogwarts.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BancoHelper extends SQLiteOpenHelper {

    public static final String NOME_BANCO = "biblioteca_hogwarts.db";
    public static final int VERSAO_BANCO = 1;

    public static final String TABELA_LIVROS = "livros";
    public static final String COLUNA_ID = "id";
    public static final String COLUNA_TITULO = "titulo";
    public static final String COLUNA_AUTOR = "autor";
    public static final String COLUNA_ANO = "ano";
    public static final String COLUNA_SECAO = "secao";

    private static final String SQL_CRIAR_TABELA =
            "CREATE TABLE " + TABELA_LIVROS + " ("
                    + COLUNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COLUNA_TITULO + " TEXT NOT NULL, "
                    + COLUNA_AUTOR + " TEXT NOT NULL, "
                    + COLUNA_ANO + " INTEGER NOT NULL, "
                    + COLUNA_SECAO + " TEXT NOT NULL)";

    public BancoHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CRIAR_TABELA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_LIVROS);
        onCreate(db);
    }
}