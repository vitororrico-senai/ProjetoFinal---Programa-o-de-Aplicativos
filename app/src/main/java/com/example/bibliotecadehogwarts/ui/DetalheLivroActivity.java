package com.example.bibliotecadehogwarts.ui;

import android.content.Intent;
import android.database.SQLException;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bibliotecadehogwarts.R;
import com.example.bibliotecadehogwarts.data.LivroDao;
import com.example.bibliotecadehogwarts.model.Livro;
import com.example.bibliotecadehogwarts.validacao.RegrasEmprestimo;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DetalheLivroActivity extends AppCompatActivity {

    public static final String EXTRA_LIVRO_ID = "livro_id";

    private static final String TAG = "DetalheLivroActivity";
    private static final long SEM_ID = -1;

    private LivroDao livroDao;
    private final RegrasEmprestimo regras = new RegrasEmprestimo();
    private long livroId = SEM_ID;

    private LivroAdapter.LivroViewHolder cardLivro;
    private TextView textAutor;
    private TextView textAno;
    private TextView textSecaoDetalhe;
    private TextView textCodigo;
    private TextView textPrazo;
    private TextView textExplicacaoPrazo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalhe_livro);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        livroDao = new LivroDao(this);
        livroId = getIntent().getLongExtra(EXTRA_LIVRO_ID, SEM_ID);
        if (livroId == SEM_ID) {
            avisarLivroNaoEncontrado();
            return;
        }

        ligarViews();
        configurarBotoes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (livroId != SEM_ID) {
            carregarLivro();
        }
    }

    private void ligarViews() {
        cardLivro = new LivroAdapter.LivroViewHolder(findViewById(R.id.cardLivro));
        textAutor = findViewById(R.id.textAutor);
        textAno = findViewById(R.id.textAno);
        textSecaoDetalhe = findViewById(R.id.textSecaoDetalhe);
        textCodigo = findViewById(R.id.textCodigo);
        textPrazo = findViewById(R.id.textPrazo);
        textExplicacaoPrazo = findViewById(R.id.textExplicacaoPrazo);
    }

    private void configurarBotoes() {
        findViewById(R.id.botaoEditar).setOnClickListener(v -> abrirEdicao());
        findViewById(R.id.botaoExcluir).setOnClickListener(v -> confirmarExclusao());
    }

    private void carregarLivro() {
        try {
            Livro livro = livroDao.buscarPorId(livroId);
            if (livro == null) {
                avisarLivroNaoEncontrado();
                return;
            }
            exibir(livro);
        } catch (SQLException e) {
            mostrarErro(R.string.erro_carregar_livro, e);
            finish();
        }
    }

    private void exibir(Livro livro) {
        cardLivro.vincular(livro, null);

        textAutor.setText(livro.getAutor());
        textAno.setText(String.valueOf(livro.getAno()));
        textSecaoDetalhe.setText(livro.getSecao());
        textCodigo.setText(getString(R.string.formato_codigo, livro.getId()));

        int prazo = regras.calcularPrazoDias(livro.getSecao());
        textPrazo.setText(getString(R.string.formato_prazo, prazo));
        textExplicacaoPrazo.setText(getString(R.string.formato_explicacao_prazo,
                RegrasEmprestimo.PRAZO_SECAO_RESTRITA, RegrasEmprestimo.PRAZO_PADRAO));
    }

    private void abrirEdicao() {
        Intent intent = new Intent(this, FormLivroActivity.class);
        intent.putExtra(FormLivroActivity.EXTRA_LIVRO_ID, livroId);
        startActivity(intent);
    }

    private void confirmarExclusao() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.titulo_confirmar_exclusao)
                .setMessage(R.string.mensagem_confirmar_exclusao)
                .setNegativeButton(R.string.botao_cancelar, null)
                .setPositiveButton(R.string.botao_confirmar_exclusao, (dialogo, botao) -> excluirLivro())
                .show();
    }

    private void excluirLivro() {
        try {
            livroDao.excluir(livroId);
            Toast.makeText(this, R.string.sucesso_exclusao, Toast.LENGTH_SHORT).show();
            finish();
        } catch (SQLException e) {
            mostrarErro(R.string.erro_excluir, e);
        }
    }

    private void avisarLivroNaoEncontrado() {
        Toast.makeText(this, R.string.livro_nao_encontrado, Toast.LENGTH_LONG).show();
        finish();
    }

    private void mostrarErro(int mensagemId, Exception e) {
        Log.e(TAG, getString(mensagemId), e);
        Toast.makeText(this, mensagemId, Toast.LENGTH_LONG).show();
    }
}