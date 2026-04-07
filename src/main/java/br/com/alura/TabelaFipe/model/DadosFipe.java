package br.com.alura.TabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosFipe(@JsonAlias("model") String modelo,
                        @JsonAlias("brand") String marca,
                        @JsonAlias("modelYear")String anoModelo,
                        @JsonAlias("codeFipe")String codigoFipe,
                        @JsonAlias("fuel")String combustivel,
                        @JsonAlias("price")String preco) {
    @Override
    public String toString() {
        return  "Modelo = " + modelo + '\n' +
                "Marca = " + marca + '\n' +
                "AnoModelo = " + anoModelo + '\n' +
                "CódigoFipe = " + codigoFipe + '\n' +
                "Combustível = " + combustivel + '\n' +
                "Preço = " + preco + '\n';
    }
}
