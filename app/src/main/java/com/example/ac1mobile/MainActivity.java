package com.example.ac1mobile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTitulo;
    private EditText editTextAutor;
    private RadioGroup radioGroupConcluido;
    private Button buttonAdicionar;

    private LinearLayout linearLayoutLivros;

    private List<Livro> livros = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextTitulo = findViewById(R.id.editTextTitulo);
        editTextAutor = findViewById(R.id.editTextAutor);
        radioGroupConcluido = findViewById(R.id.radioGroup);
        buttonAdicionar = findViewById(R.id.buttonAdicionar);
        linearLayoutLivros = findViewById(R.id.linearLayoutLivros);
        buttonAdicionar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                adicionarLivro();
            }
        });

    }

    private void adicionarLivro() {
        String titulo = editTextTitulo.getText().toString().trim();
        String autor = editTextAutor.getText().toString().trim();

        int selectedRadioButtonId = radioGroupConcluido.getCheckedRadioButtonId();

        if (selectedRadioButtonId == -1) {
            Toast.makeText(this, "Por favor, selecione se a leitura foi concluída.", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean concluido = (selectedRadioButtonId == R.id.radio_opcao1);

        if (titulo.isEmpty() || autor.isEmpty()) {
            Toast.makeText(this, "Título e Autor são obrigatórios!", Toast.LENGTH_SHORT).show();
            return;
        }

        Livro novoLivro = new Livro(titulo, autor, concluido);
        livros.add(novoLivro);
        exibirLivros();
        limparCampos();
    }

    private void exibirLivros() {
        linearLayoutLivros.removeAllViews();


        for (Livro livro : livros) {
            TextView textViewLivro = new TextView(this);

            String status = livro.getLido() ? " (Lido)" : " (Não lido)";
            String infoLivro = "Título: " + livro.getTitulo() + "\nAutor: " + livro.getAutor() + status;

            textViewLivro.setText(infoLivro);
            textViewLivro.setTextSize(16f);
            textViewLivro.setPadding(0, 8, 0, 8);

            linearLayoutLivros.addView(textViewLivro);
        }
    }


    private void limparCampos() {
        editTextTitulo.setText("");
        editTextAutor.setText("");
        radioGroupConcluido.clearCheck();
        editTextTitulo.requestFocus();
    }
}