package com.example.intermediario;

public class Uchiha extends Ninja {
    public String habilidadeEspecial;

    public String mostrarHabilidadeEspecial() {
        return "A habilidade especial do ninja " + nome + " é: " + habilidadeEspecial;
    }

    @Override
    public String mostrarInformacoes() {
        return super.mostrarInformacoes() + ". " + mostrarHabilidadeEspecial();
    }
}
