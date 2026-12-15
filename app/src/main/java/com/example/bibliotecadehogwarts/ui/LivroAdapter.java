package com.example.bibliotecadehogwarts.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bibliotecadehogwarts.R;
import com.example.bibliotecadehogwarts.model.Livro;

import java.util.ArrayList;
import java.util.List;

public class LivroAdapter extends RecyclerView.Adapter<LivroAdapter.LivroViewHolder> {

    public interface OnLivroClickListener {
        void onLivroClick(Livro livro);
    }

    private final List<Livro> livros = new ArrayList<>();
    private final OnLivroClickListener listener;

    public LivroAdapter(OnLivroClickListener listener) {
        this.listener = listener;
    }

    //troca de livros
    public void setLivros(List<Livro> novosLivros) {
        livros.clear();
        livros.addAll(novosLivros);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public LivroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_livro, parent, false);
        return new LivroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LivroViewHolder holder, int position) {
        holder.vincular(livros.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return livros.size();
    }

    static class LivroViewHolder extends RecyclerView.ViewHolder {

        private final TextView textTitulo;
        private final TextView textAutorAno;
        private final TextView textSecao;

        LivroViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitulo = itemView.findViewById(R.id.textTitulo);
            textAutorAno = itemView.findViewById(R.id.textAutorAno);
            textSecao = itemView.findViewById(R.id.textSecao);
        }

        void vincular(Livro livro, OnLivroClickListener listener) {
            Context context = itemView.getContext();

            textTitulo.setText(livro.getTitulo());
            textAutorAno.setText(context.getString(R.string.formato_autor_ano,
                    livro.getAutor(), livro.getAno()));
            textSecao.setText(livro.getSecao());

            boolean restrita = Livro.SECAO_RESTRITA.equals(livro.getSecao());
            int corFundo = ContextCompat.getColor(context, restrita ? R.color.preto : R.color.amarelo);
            int corTexto = ContextCompat.getColor(context, restrita ? R.color.amarelo : R.color.preto);
            textSecao.setBackgroundTintList(ColorStateList.valueOf(corFundo));
            textSecao.setTextColor(corTexto);

            if (listener != null) {
                itemView.setOnClickListener(v -> listener.onLivroClick(livro));
            }
        }
    }
}