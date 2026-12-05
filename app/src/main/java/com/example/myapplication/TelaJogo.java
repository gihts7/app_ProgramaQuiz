package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class TelaJogo extends AppCompatActivity {

    ArrayList<Pergunta> perguntasFaceis = new ArrayList<>();
    ArrayList<Pergunta> perguntasMedias = new ArrayList<>();
    ArrayList<Pergunta> perguntasDificeis = new ArrayList<>();

    ArrayList<Pergunta> perguntasDoJogo = new ArrayList<>();

    TextView txtNivel;
    TextView txtContador;
    TextView txtPergunta;

    RadioGroup radioGroupAlternativas;
    RadioButton radioAlternativa1;
    RadioButton radioAlternativa2;
    RadioButton radioAlternativa3;
    RadioButton radioAlternativa4;

    String nomeJogador;
    String nivelExibicao;

    int perguntaAtual = 0;
    int acertos = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_jogo);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNivel = findViewById(R.id.textView6);
        txtContador = findViewById(R.id.textView7);
        txtPergunta = findViewById(R.id.textView8);

        radioGroupAlternativas = findViewById(R.id.radioGroupAlternativas);
        radioAlternativa1 = findViewById(R.id.radioAlternativa1);
        radioAlternativa2 = findViewById(R.id.radioAlternativa2);
        radioAlternativa3 = findViewById(R.id.radioAlternativa3);
        radioAlternativa4 = findViewById(R.id.radioAlternativa4);

        criarPerguntas();

        nomeJogador = getIntent().getStringExtra("nome");
        String dificuldade = getIntent().getStringExtra("dificuldade");

        if ("facil".equals(dificuldade)) {
            perguntasDoJogo.addAll(perguntasFaceis);
            nivelExibicao = "Fácil";
        } else if ("medio".equals(dificuldade)) {
            perguntasDoJogo.addAll(perguntasMedias);
            nivelExibicao = "Médio";
        } else {
            perguntasDoJogo.addAll(perguntasDificeis);
            nivelExibicao = "Difícil";
        }

        mostrarPergunta();
    }

    public void criarPerguntas(){

        // PERGUNTAS FÁCEIS

        perguntasFaceis.add(new Pergunta(
                "O que significa HTML?",
                "HyperText Markup Language",
                "HighText Machine Language",
                "Hyper Transfer Markup Language",
                "Home Tool Markup Language",
                1
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual linguagem é usada principalmente para estilizar páginas web?",
                "Java",
                "Python",
                "CSS",
                "PHP",
                3
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual símbolo é usado para terminar uma instrução em Java?",
                ":",
                ";",
                ".",
                ",",
                2
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual linguagem é utilizada principalmente para adicionar interatividade a páginas web?",
                "JavaScript",
                "HTML",
                "CSS",
                "SQL",
                1
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual destes é um tipo de dado inteiro em Java?",
                "String",
                "boolean",
                "int",
                "double",
                3
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual comando é utilizado para mostrar uma mensagem no console em Java?",
                "print()",
                "System.out.println()",
                "console.log()",
                "echo",
                2
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual destes símbolos é utilizado para iniciar um bloco de código em Java?",
                "(",
                "[",
                "{",
                "<",
                3
        ));

        perguntasFaceis.add(new Pergunta(
                "O que significa CSS?",
                "Computer Style System",
                "Cascading Style Sheets",
                "Creative Style Sheets",
                "Code Style System",
                2
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual estrutura é utilizada para tomar decisões em um programa?",
                "if",
                "while",
                "for",
                "class",
                1
        ));

        perguntasFaceis.add(new Pergunta(
                "Qual destes é utilizado para repetir um bloco de código?",
                "String",
                "int",
                "for",
                "boolean",
                3
        ));


        // PERGUNTAS MÉDIAS

        perguntasMedias.add(new Pergunta(
                "Qual estrutura é utilizada para repetir um bloco de código enquanto uma condição for verdadeira?",
                "if",
                "while",
                "switch",
                "class",
                2
        ));

        perguntasMedias.add(new Pergunta(
                "Em Java, qual palavra-chave é utilizada para criar um objeto?",
                "new",
                "create",
                "object",
                "make",
                1
        ));

        perguntasMedias.add(new Pergunta(
                "Qual é a principal diferença entre uma variável int e uma variável double em Java?",
                "int armazena textos e double números",
                "int armazena números inteiros e double números decimais",
                "double armazena apenas textos",
                "Não existe diferença",
                2
        ));

        perguntasMedias.add(new Pergunta(
                "Qual operador é utilizado para comparar se dois valores são iguais em Java?",
                "=",
                "==",
                "!=",
                ">=",
                2
        ));

        perguntasMedias.add(new Pergunta(
                "Qual estrutura permite executar diferentes blocos de código dependendo de um valor?",
                "for",
                "while",
                "switch",
                "boolean",
                3
        ));

        perguntasMedias.add(new Pergunta(
                "Em Java, qual palavra-chave é utilizada para criar uma classe?",
                "object",
                "class",
                "new",
                "public",
                2
        ));

        perguntasMedias.add(new Pergunta(
                "Qual estrutura de repetição é mais indicada quando sabemos previamente quantas vezes o código será executado?",
                "if",
                "switch",
                "for",
                "else",
                3
        ));

        perguntasMedias.add(new Pergunta(
                "Qual tipo de dado em Java é utilizado para armazenar valores verdadeiro ou falso?",
                "String",
                "int",
                "double",
                "boolean",
                4
        ));

        perguntasMedias.add(new Pergunta(
                "O que acontece quando utilizamos break dentro de um switch em Java?",
                "Reinicia o programa",
                "Encerra o switch",
                "Repete o switch",
                "Cria uma nova condição",
                2
        ));

        perguntasMedias.add(new Pergunta(
                "Qual operador lógico retorna verdadeiro somente quando as duas condições são verdadeiras?",
                "||",
                "!",
                "&&",
                "==",
                3
        ));


        // PERGUNTAS DIFÍCEIS

        perguntasDificeis.add(new Pergunta(
                "Qual princípio da Programação Orientada a Objetos permite que uma classe herde características de outra?",
                "Encapsulamento",
                "Polimorfismo",
                "Herança",
                "Abstração",
                3
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual conceito da Programação Orientada a Objetos permite ocultar os detalhes internos de um objeto?",
                "Herança",
                "Polimorfismo",
                "Encapsulamento",
                "Loop",
                3
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual conceito permite que objetos de diferentes classes sejam tratados através de uma mesma interface?",
                "Encapsulamento",
                "Polimorfismo",
                "Herança",
                "Declaração",
                2
        ));

        perguntasDificeis.add(new Pergunta(
                "Em Java, qual é a principal função do método construtor?",
                "Excluir um objeto",
                "Inicializar um objeto",
                "Repetir um código",
                "Encerrar o programa",
                2
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual palavra-chave em Java impede que uma classe seja herdada?",
                "static",
                "private",
                "final",
                "protected",
                3
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual estrutura é utilizada para tratar exceções em Java?",
                "if e else",
                "try e catch",
                "for e while",
                "switch e case",
                2
        ));

        perguntasDificeis.add(new Pergunta(
                "Em Programação Orientada a Objetos, o que é uma classe abstrata?",
                "Uma classe que não possui atributos",
                "Uma classe utilizada apenas para banco de dados",
                "Uma classe que pode conter métodos abstratos e não pode ser instanciada diretamente",
                "Uma classe que possui apenas métodos estáticos",
                3
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual estrutura de dados é mais adequada para armazenar elementos em uma relação de chave e valor?",
                "ArrayList",
                "Stack",
                "HashMap",
                "Queue",
                3
        ));

        perguntasDificeis.add(new Pergunta(
                "Em Java, qual palavra-chave é utilizada para fazer uma classe implementar uma interface?",
                "extends",
                "implements",
                "interface",
                "inherit",
                2
        ));

        perguntasDificeis.add(new Pergunta(
                "Qual é o principal objetivo do garbage collector (coletor de lixo) em Java?",
                "Excluir automaticamente objetos que não estão mais sendo utilizados",
                "Corrigir erros de sintaxe automaticamente",
                "Organizar os métodos de uma classe",
                "Converter variáveis em objetos",
                1
        ));

    }

    public void mostrarPergunta() {

        Pergunta pergunta = perguntasDoJogo.get(perguntaAtual);

        txtNivel.setText("Nível " + nivelExibicao);
        txtContador.setText("Pergunta " + (perguntaAtual + 1) + "/10");
        txtPergunta.setText(pergunta.getEnunciado());

        radioAlternativa1.setText(pergunta.getAlternativa1());
        radioAlternativa2.setText(pergunta.getAlternativa2());
        radioAlternativa3.setText(pergunta.getAlternativa3());
        radioAlternativa4.setText(pergunta.getAlternativa4());

        radioGroupAlternativas.clearCheck();
    }

    public void confirmarResposta(View view) {

        int idSelecionado = radioGroupAlternativas.getCheckedRadioButtonId();

        if (idSelecionado == -1) {
            Toast.makeText(this, R.string.selecione_alternativa, Toast.LENGTH_SHORT).show();
            return;
        }

        int alternativaEscolhida;
        if (idSelecionado == R.id.radioAlternativa1) {
            alternativaEscolhida = 1;
        } else if (idSelecionado == R.id.radioAlternativa2) {
            alternativaEscolhida = 2;
        } else if (idSelecionado == R.id.radioAlternativa3) {
            alternativaEscolhida = 3;
        } else {
            alternativaEscolhida = 4;
        }

        Pergunta pergunta = perguntasDoJogo.get(perguntaAtual);

        if (alternativaEscolhida == pergunta.getRespostaCorreta()) {
            acertos++;
        }

        perguntaAtual++;

        if (perguntaAtual < perguntasDoJogo.size()) {
            mostrarPergunta();
        } else {
            Intent intent = new Intent(this, TelaResultado.class);
            intent.putExtra("nome", nomeJogador);
            intent.putExtra("acertos", acertos);
            startActivity(intent);
            finish();
        }
    }
}
