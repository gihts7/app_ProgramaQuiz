package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaResultado extends AppCompatActivity {

    String nomeJogador;
    int acertos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        nomeJogador = getIntent().getStringExtra("nome");
        acertos = getIntent().getIntExtra("acertos", 0);

        if (nomeJogador == null || nomeJogador.isEmpty()) {
            nomeJogador = "Jogador";
        }

        TextView textViewParabens = findViewById(R.id.textViewParabens);
        TextView textViewDesempenho = findViewById(R.id.textViewDesempenho);
        TextView textViewAcertos = findViewById(R.id.textViewAcertos);

        textViewParabens.setText("Parabéns, " + nomeJogador + "!");
        textViewAcertos.setText(acertos + "/10");

        String mensagem;
        if (acertos <= 3) {
            mensagem = getString(R.string.mensagem_baixo);
        } else if (acertos <= 6) {
            mensagem = getString(R.string.mensagem_medio);
        } else {
            mensagem = getString(R.string.mensagem_alto);
        }
        textViewDesempenho.setText(mensagem);

    }

    public void reiniciarJogo(View view) {
        new AlertDialog.Builder(this)
                .setTitle("Reiniciar jogo")
                .setMessage("Deseja reiniciar o jogo?")
                .setNegativeButton("Não", null)
                .setPositiveButton("Sim", (dialog, which) -> {
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .show();
    }
}
