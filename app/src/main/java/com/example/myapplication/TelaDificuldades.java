package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaDificuldades extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_dificuldades);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void comoJogar(View view){
        Intent intent = new Intent(this, ComoJogar.class);
        startActivity(intent);
    }

    public void facil(View view){
        Intent intent = new Intent(this, TelaJogo.class);
        intent.putExtra("dificuldade", "facil");
        intent.putExtra("nome", getIntent().getStringExtra("nome"));
        startActivity(intent);
    }

    public void medio(View view){
        Intent intent = new Intent(this, TelaJogo.class);
        intent.putExtra("dificuldade", "medio");
        intent.putExtra("nome", getIntent().getStringExtra("nome"));
        startActivity(intent);
    }

    public void dificil(View view){
        Intent intent = new Intent(this, TelaJogo.class);
        intent.putExtra("dificuldade", "dificil");
        intent.putExtra("nome", getIntent().getStringExtra("nome"));
        startActivity(intent);
    }

}
