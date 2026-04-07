package br.com.alura.TabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Dados (@JsonAlias("code") String codigo,
                     @JsonAlias("name") String nome){
    @Override
    public String toString() {
        return "Código = "+codigo+ " | Nome = "+nome;
    }
}
