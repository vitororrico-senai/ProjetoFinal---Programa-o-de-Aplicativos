package com.example.bibliotecadehogwarts.ui;

import android.database.SQLException;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.bibliotecadehogwarts.R;
import com.example.bibliotecadehogwarts.data.LivroDao;
import com.example.bibliotecadehogwarts.model.Livro;
import com.example.bibliotecadehogwarts.validacao.DadosInvalidosException;
import com.example.bibliotecadehogwarts.validacao.LivroValidator;

import java.util.Arrays;

//cadastro e edição de livros (RF01, RF04, RF06).

public class FormLivroActivity extends AppCompatActivity {

    public static final String EXTRA_LIVRO_ID = "livro_id";

    private static final String TAG = "FormLivroActivity";
    private static final long SEM_ID = -1;

    private EditText editTitulo;
    private EditText editAutor;
    private EditText editAno;
    private Spinner spinnerSecao;

    private LivroDao livroDao;
    private final LivroValidator validador = new LivroValidator();
    private long livroId = SEM_ID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_form_livro);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        livroDao = new LivroDao(this);
        ligarCampos();
        configurarSpinner();

        livroId = getIntent().getLongExtra(EXTRA_LIVRO_ID, SEM_ID);
        if (isEdicao() && savedInstanceState == null) {
            carregarLivro();
        }

        findViewById(R.id.botaoSalvar).setOnClickListener(v -> salvar());
    }

    private void ligarCampos() {
        editTitulo = findViewById(R.id.editTitulo);
        editAutor = findViewById(R.id.editAutor);
        editAno = findViewById(R.id.editAno);
        spinnerSecao = findViewById(R.id.spinnerSecao);
    }

    private void configurarSpinner() {
        ArrayAdapter<String> adapterSecoes =
                new ArrayAdapter<>(this, R.layout.item_secao, Livro.SECOES);
        adapterSecoes.setDropDownViewResource(R.layout.item_secao);
        spinnerSecao.setAdapter(adapterSecoes);
    }

    private boolean isEdicao() {
        return livroId != SEM_ID;
    }

    private void carregarLivro() {
        try {
            Livro livro = livroDao.buscarPorId(livroId);
            if (livro == null) {
                Toast.makeText(this, R.string.livro_nao_encontrado, Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            preencherCampos(livro);
        } catch (SQLException e) {
            mostrarErro(R.string.erro_carregar_livro, e);
            finish();
        }
    }

    private void preencherCampos(Livro livro) {
        editTitulo.setText(livro.getTitulo());
        editAutor.setText(livro.getAutor());
        editAno.setText(String.valueOf(livro.getAno()));

        int posicao = Arrays.asList(Livro.SECOES).indexOf(livro.getSecao());
        if (posicao >= 0) {
            spinnerSecao.setSelection(posicao);
        }
    }

    private void salvar() {
        Livro livro = lerFormulario();

        try {
            validador.validar(livro);
        } catch (DadosInvalidosException e) {
            mostrarErroNoCampo(e);
            return;
        }

        try {
            if (isEdicao()) {
                livroDao.atualizar(livro);
                Toast.makeText(this, R.string.sucesso_edicao, Toast.LENGTH_SHORT).show();
            } else {
                livroDao.inserir(livro);
                Toast.makeText(this, R.string.sucesso_cadastro, Toast.LENGTH_SHORT).show();
            }
            finish();
        } catch (SQLException e) {
            mostrarErro(R.string.erro_salvar, e);
        }
    }

    private Livro lerFormulario() {
        Livro livro = new Livro(
                textoDe(editTitulo),
                textoDe(editAutor),
                lerAno(),
                (String) spinnerSecao.getSelectedItem());
        if (isEdicao()) {
            livro.setId(livroId);
        }
        return livro;
    }

    private String textoDe(EditText campo) {
        return campo.getText().toString().trim();
    }

    //converte o ano digitado vazio ou inválido vira 0
    private int lerAno() {
        try {
            return Integer.parseInt(textoDe(editAno));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void mostrarErroNoCampo(DadosInvalidosException e) {
        switch (e.getCampo()) {
            case DadosInvalidosException.CAMPO_TITULO:
                marcarErro(editTitulo, e.getMessage());
                break;
            case DadosInvalidosException.CAMPO_AUTOR:
                marcarErro(editAutor, e.getMessage());
                break;
            case DadosInvalidosException.CAMPO_ANO:
                marcarErro(editAno, e.getMessage());
                break;
            default:
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                break;
        }
    }

    private void marcarErro(EditText campo, String mensagem) {
        campo.setError(mensagem);
        campo.requestFocus();
    }

    private void mostrarErro(int mensagemId, Exception e) {
        Log.e(TAG, getString(mensagemId), e);
        Toast.makeText(this, mensagemId, Toast.LENGTH_LONG).show();
    }
}