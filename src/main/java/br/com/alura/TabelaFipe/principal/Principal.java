package br.com.alura.TabelaFipe.principal;

import br.com.alura.TabelaFipe.model.Dados;
import br.com.alura.TabelaFipe.model.DadosFipe;
import br.com.alura.TabelaFipe.service.ConsumoApi;
import br.com.alura.TabelaFipe.service.ConverteDados;

import java.text.Normalizer;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String URL_BASE = "https://fipe.parallelum.com.br/api/v2/";
    public void exibeMenu(){
        var menu = """
                *** OPÇÕES ***
                Carro
                Moto
                Caminhão
                
                Digite uma das opções para consultar
                """;
        System.out.println(menu);
        var opcao = leitura.nextLine();
        String endereco = null;

        opcao = removerAcentos(opcao);

        if(opcao.toLowerCase().contains("carro") || opcao.toLowerCase().contains("caminhonete")){
            endereco = URL_BASE +"cars/brands";
        }else if(opcao.toLowerCase().contains("mot")){
            endereco = URL_BASE +"motorcycles/brands";
        }else if(opcao.toLowerCase().contains("caminhao") || opcao.toLowerCase().contains("carreta")){
            endereco = URL_BASE +"trucks/brands";
        }else{
            System.out.println("Opção inválida");
            exibeMenu();
        }
        var json = consumo.obterDados(endereco);
        //System.out.println(json);

        var marcas = conversor.obterLista(json, Dados.class);
        marcas.stream()
                .sorted(Comparator.comparing(Dados::codigo))
                .forEach(System.out::println);

        var codigoMarca = lerCodigoValido("Insira o código da marca para consulta:", marcas);

        json = consumo.obterDados(endereco + "/"+ codigoMarca+"/models");
        //System.out.println(json);

        var modelos = conversor.obterLista(json, Dados.class);
        modelos.stream()
                .sorted(Comparator.comparing(Dados::codigo))
                .forEach(System.out::println);

        var codigoModelo = lerCodigoValido("Insira o código do modelo para consulta:", modelos);

        json = consumo.obterDados(endereco + "/"+ codigoMarca+"/models/" +codigoModelo+"/years");
        var anos = conversor.obterLista(json, Dados.class);
        anos.stream()
                .sorted(Comparator.comparing(Dados::codigo))
                .forEach(System.out::println);

        var anoModelo = lerCodigoValido("Insira o código do ano do modelo para consulta", anos);

        json = consumo.obterDados(endereco + "/"+ codigoMarca+"/models/" +codigoModelo+"/years/"+anoModelo);
        var dadosFipe = conversor.obterDados(json, DadosFipe.class);
        System.out.println(dadosFipe);
    }
    public String removerAcentos(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase();
    }
    private String lerCodigoValido(String mensagem, List<Dados> listaExistente) {
        Scanner leitura = new Scanner(System.in);
        while (true) {
            System.out.println(mensagem);
            String entrada = leitura.nextLine();

            boolean existe = listaExistente.stream()
                    .anyMatch(d -> d.codigo().equalsIgnoreCase(entrada));

            if (existe) {
                return entrada; // Sai do método com o código correto
            }

            System.out.println("Código inválido! Escolha um código da lista acima.");
        }
    }
}


