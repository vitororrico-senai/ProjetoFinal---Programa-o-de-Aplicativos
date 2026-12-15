package com.example.bibliotecadehogwarts.ui;

import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bibliotecadehogwarts.R;
import com.example.bibliotecadehogwarts.data.LivroDao;
import com.example.bibliotecadehogwarts.model.Livro;

import java.util.List;


public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    private LivroDao livroDao;
    private LivroAdapter adapter;
    private TextView textVazio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        livroDao = new LivroDao(this);
        configurarLista();
        configurarBotaoNovo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLivros();
    }

    private void configurarLista() {
        textVazio = findViewById(R.id.textVazio);

        RecyclerView recycler = findViewById(R.id.recyclerLivros);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LivroAdapter(this::abrirDetalhes);
        recycler.setAdapter(adapter);
    }

    private void configurarBotaoNovo() {
        findViewById(R.id.botaoNovoLivro).setOnClickListener(v ->
                startActivity(new Intent(this, FormLivroActivity.class)));
    }

    private void carregarLivros() {
        try {
            List<Livro> livros = livroDao.listarTodos();
            adapter.setLivros(livros);
            textVazio.setVisibility(livros.isEmpty() ? View.VISIBLE : View.GONE);
        } catch (SQLException e) {
            mostrarErro(R.string.erro_carregar_lista, e);
        }
    }

    private void abrirDetalhes(Livro livro) {
        Intent intent = new Intent(this, DetalheLivroActivity.class);
        intent.putExtra(DetalheLivroActivity.EXTRA_LIVRO_ID, livro.getId());
        startActivity(intent);
    }

    private void mostrarErro(int mensagemId, Exception e) {
        Log.e(TAG, getString(mensagemId), e);
        Toast.makeText(this, mensagemId, Toast.LENGTH_LONG).show();
    }
}