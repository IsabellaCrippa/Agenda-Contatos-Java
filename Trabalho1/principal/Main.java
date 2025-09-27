package Trabalho1.principal;

import Trabalho1.model.Contato;
import Trabalho1.util.Fileutil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static HashMap<String, Contato> agenda = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== AGENDA DE CONTATOS ===");
            System.out.println("1- Importar Contatos");
            System.out.println("2- Exportar Contatos");
            System.out.println("3- Inserir Contato");
            System.out.println("4- Remover Contato por Telefone");
            System.out.println("5- Remover Contato por Nome");
            System.out.println("6- Localizar Contato por Nome");
            System.out.println("7- Localizar Contato por Telefone");
            System.out.println("8- Listar todos os contatos");
            System.out.println("9- Realizar chamada");
            System.out.println("10- Limpar Agenda");
            System.out.println("11- Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch(opcao) {
                case 1: importarContatos(); break;
                case 2: exportarContatos(); break;
                case 3: inserirContato(); break;
                case 4: removerPorTelefone(); break;
                case 5: removerPorNome(); break;
                case 6: localizarPorNome(); break;
                case 7: localizarPorTelefone(); break;
                case 8: listarContatos(); break;
                case 9: realizarChamada(); break;
                case 10: limparAgenda(); break;
                case 11: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while(opcao != 11);
    }

    private static void importarContatos() {
        System.out.print("Digite o caminho do arquivo: ");
        String caminho = scanner.nextLine();
        
        try {
            List<String> linhas = Fileutil.readLines(caminho);
            for(String linha : linhas) {
                String[] dados = linha.split("@");
                if(dados.length == 3) {
                    Contato contato = new Contato(dados[0].trim(), dados[1].trim(), dados[2].trim());
                    agenda.put(contato.getTelefone(), contato);
                }
            }
            System.out.println("Contatos importados com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao importar: " + e.getMessage());
        }
    }

    private static void exportarContatos() {
        System.out.print("Digite o caminho para salvar: ");
        String caminho = scanner.nextLine();
        
        try {
            List<String> linhas = new ArrayList<>();
            for(Contato contato : agenda.values()) {
                linhas.add(contato.getNome() + "@" + contato.getTelefone() + "@" + contato.getEndereco());
            }
            Fileutil.writeLines(caminho, linhas);
            System.out.println("Contatos exportados com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao exportar: " + e.getMessage());
        }
    }

    private static void inserirContato() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        
        if(nome.length() > 30) nome = nome.substring(0, 30);
        if(telefone.length() > 11) telefone = telefone.substring(0, 11);
        if(endereco.length() > 100) endereco = endereco.substring(0, 100);
        
        Contato contato = new Contato(nome, telefone, endereco);
        agenda.put(telefone, contato);
        System.out.println("Contato adicionado!");
    }

    private static void removerPorTelefone() {
        System.out.print("Digite o telefone: ");
        String telefone = scanner.nextLine();
        if(agenda.containsKey(telefone)) {
            agenda.remove(telefone);
            System.out.println("Contato removido!");
        } else {
            System.out.println("Contato não encontrado!");
        }
    }

    private static void removerPorNome() {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        agenda.entrySet().removeIf(entry -> entry.getValue().getNome().equalsIgnoreCase(nome));
        System.out.println("Contatos removidos!");
    }

    private static void localizarPorNome() {
        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();
        for(Contato contato : agenda.values()) {
            if(contato.getNome().equalsIgnoreCase(nome)) {
                System.out.println(contato);
            }
        }
    }

    private static void localizarPorTelefone() {
        System.out.print("Digite o telefone: ");
        String telefone = scanner.nextLine();
        Contato contato = agenda.get(telefone);
        if(contato != null) {
            System.out.println(contato);
        } else {
            System.out.println("Contato não encontrado!");
        }
    }

    private static void listarContatos() {
        if(agenda.isEmpty()) {
            System.out.println("Agenda vazia!");
        } else {
            for(Contato contato : agenda.values()) {
                System.out.println(contato);
            }
        }
    }

    private static void realizarChamada() {
        System.out.print("Digite o telefone: ");
        String telefone = scanner.nextLine();
        Contato contato = agenda.get(telefone);
        if(contato != null) {
            System.out.println("Chamando... " + contato);
        } else {
            System.out.println("Contato não encontrado!");
        }
    }

    private static void limparAgenda() {
        agenda.clear();
        System.out.println("Agenda limpa!");
    }
}