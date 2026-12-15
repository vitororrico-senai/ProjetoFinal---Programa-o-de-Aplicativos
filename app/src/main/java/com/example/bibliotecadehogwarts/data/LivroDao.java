package com.example.bibliotecadehogwarts.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.example.bibliotecadehogwarts.model.Livro;

import java.util.ArrayList;
import java.util.List;

//acesso aos dados + CRUD
public class LivroDao {

    private static final String WHERE_ID = BancoHelper.COLUNA_ID + " = ?";

    private final BancoHelper helper;

    //cria o DAO
    public LivroDao(Context context) {
        this.helper = new BancoHelper(context.getApplicationContext());
    }

    //cadastra
    public long inserir(Livro livro) {
        SQLiteDatabase db = helper.getWritableDatabase();
        long id = db.insertOrThrow(BancoHelper.TABELA_LIVROS, null, criarValores(livro));
        livro.setId(id);
        return id;
    }

    //lista
    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        try (Cursor cursor = db.query(BancoHelper.TABELA_LIVROS, null, null, null,
                null, null, BancoHelper.COLUNA_TITULO + " ASC")) {
            while (cursor.moveToNext()) {
                livros.add(cursorParaLivro(cursor));
            }
        }
        return livros;
    }

    //busca
    public Livro buscarPorId(long id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        try (Cursor cursor = db.query(BancoHelper.TABELA_LIVROS, null, WHERE_ID,
                argumentoId(id), null, null, null)) {
            if (cursor.moveToFirst()) {
                return cursorParaLivro(cursor);
            }
        }
        return null;
    }

   //atualiza
    public int atualizar(Livro livro) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.update(BancoHelper.TABELA_LIVROS, criarValores(livro), WHERE_ID,
                argumentoId(livro.getId()));
    }

    //exclui
    public int excluir(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        return db.delete(BancoHelper.TABELA_LIVROS, WHERE_ID, argumentoId(id));
    }

    //converte
    private ContentValues criarValores(Livro livro) {
        ContentValues valores = new ContentValues();
        valores.put(BancoHelper.COLUNA_TITULO, livro.getTitulo());
        valores.put(BancoHelper.COLUNA_AUTOR, livro.getAutor());
        valores.put(BancoHelper.COLUNA_ANO, livro.getAno());
        valores.put(BancoHelper.COLUNA_SECAO, livro.getSecao());
        return valores;
    }

    //monta
    private Livro cursorParaLivro(Cursor cursor) {
        return new Livro(
                cursor.getLong(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_TITULO)),
                cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_AUTOR)),
                cursor.getInt(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_ANO)),
                cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_SECAO)));
    }

    //transforma
    private String[] argumentoId(long id) {
        return new String[]{String.valueOf(id)};
    }
}