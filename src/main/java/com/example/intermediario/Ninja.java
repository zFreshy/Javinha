package com.example.intermediario;

public class Ninja {
    String nome, missao, nivelDificuldade, statusMissao;
    int idade;

    public String mostrarInformacoes() {
        return "O ninja " + nome + " tem " + idade + " anos, possui a missão " + missao + " de dificuldade " + nivelDificuldade + " e o status da missão é " + statusMissao;
    }
}
