/*
 * App - TP (última parte)
 * Métodos: cadastrarVoo() e procurarVoos() - Paula Meireles
 *
 * USO DE IA: Claude Opus 5.5 (claude-opus-5-5), usado como tutor
 * para revisar o código.
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static List<Cliente> 
    clientes = new ArrayList<>();
    private static List<Rota> rotas = new ArrayList<>();
    private static List<Voo> voos = new ArrayList<>();
    private static List<Bilhete> bilhetes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void procurarVoos() {
        Cidade[] cidades = Cidade.values();
        for (int i = 0; i < cidades.length; i++) {
            System.out.println((i + 1) + " - " + cidades[i]);
        }

        System.out.println("Origem: ");

        int escolhaOrigem = scanner.nextInt();
        Cidade origem = cidades[escolhaOrigem - 1];

        System.out.println("Destino: ");
        int escolhaDestino = scanner.nextInt();
        Cidade destino = cidades[escolhaDestino - 1];

        System.out.println("Data do voo (dd/MM/aaaa): ");
        String textoData = scanner.next();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data = LocalDate.parse(textoData, formato);

        System.out.println("Buscando: " + origem + " -> " + destino + " em " + data);
        boolean encontrou = false;
        for (Voo voo : voos) {
            if ((voo.getRota().getOrigem() == origem) &&
                    (voo.getRota().getDestino() == destino) &&
                    (voo.getData().equals(data)) &&
                    (voo.temLugarDisponivel())) {
                
                    System.out.println(voo.getRota() + " em " + voo.getData());
                    encontrou = true;
            }
        }
        if(!encontrou){
            System.out.println("Nenhum voo encontrado");
        }
    }

    public static void cadastrarVoo() {
        for (int i = 0; i < rotas.size(); i++) {
            System.out.println((i + 1) + " - " + rotas.get(i));
        }
        System.out.println("Escolha a rota");
        int escolha = scanner.nextInt();
        Rota rotaEscolhida = rotas.get(escolha - 1);
        System.out.println("Voce escolheu: " + rotaEscolhida);

        System.out.println("Data do voo (dd/MM/aaaa): ");
        String textoData = scanner.next();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data = LocalDate.parse(textoData, formato);
        System.out.println("Data: " + data);
        System.out.println("Preço base: ");
        double preco = scanner.nextDouble();

        Voo novoVoo = new Voo(rotaEscolhida, data, preco);
        voos.add(novoVoo);
        System.out.println("Voo cadastrado: " + novoVoo.getRota() + " em " + novoVoo.getData());

    }
    public static void cadastrarCliente(){
        System.out.print("informe o nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("informe o sobrenome do cliente: ");
        String sobrenome = scanner.nextLine();
        String numeroRegistro = String.valueOf(clientes.size() + 1);
        System.out.println("Cliente cadastrado com numero de registro: " + numeroRegistro);
        Cliente cliente = new Cliente(nome, sobrenome, numeroRegistro);
        clientes.add(cliente);
    }
    public static void comprarBilhete(){
        System.out.print("Informe seu número de registro: ");
        String registro = scanner.nextLine();
        Cliente cliente = null;
        for (Cliente c : clientes) {
            if (c.getNumeroRegistro().equals(registro)) {
                cliente = c;
            }
        }

        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        if(bilhetes.isEmpty()){
            System.out.println("Nenhum bilhete disponível.");
            return;
        }
        for (int i = 0; i < bilhetes.size(); i++) {
            System.out.println((i + 1) + " - " + bilhetes.get(i));
        }
        System.out.print("Informe o número do bilhete escolhido: ");
        String escolha = scanner.nextLine();
        int escolhaBilhete = Integer.parseInt(escolha);
        Bilhete bilhete = bilhetes.get(escolhaBilhete-1);

        for (Voo voo : bilhete.getVoos()) {
            if (!voo.temLugarDisponivel()){
                System.out.println("Um dos voos desse bilhete está lotado.");
                return;
            }
        }
        for (Voo voo : bilhete.getVoos()) {
            voo.ocuparLugar();
            }
        cliente.adicionarBilhete(bilhete);
        System.out.println("Bilhete comprado com sucesso");
    }

    public static void gerarRotas() {
        Cidade[] cidades = Cidade.values();
        int numero = 1;
        for (Cidade origem : cidades) {
            for (Cidade destino : cidades) {
                if (origem != destino) {
                    String codigo = String.format("%04d", numero);
                    rotas.add(new Rota(codigo, origem, destino));
                    numero++;
                }
            }
        }
    }

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar voo");
        System.out.println("3 - Procurar voos");
        System.out.println("4 - Criar bilhete");
        System.out.println("5 - Comprar bilhete");
        System.out.println("0 - Sair");
        System.out.println("Escolha uma opção: ");
    }

    public static void criarBilhete() {
        if (voos.isEmpty()) {
            System.out.println("Nenhum voo cadastrado.");
            return;
        }
        for (int i = 0; i < voos.size(); i++) {
            Voo voo = voos.get(i);
            System.out.println((i + 1) + " - " + voo.getRota() + " em " + voo.getData());
        }

        System.out.println("Escolha o primeiro voo: ");
        int escolha = scanner.nextInt();
        if (escolha < 1 || escolha > voos.size()) {
            System.out.println("Voo inválido.");
            return;
        }
        Bilhete bilhete = new Bilhete(voos.get(escolha - 1));

        System.out.println("Próximo voo (0 para finalizar): ");
        escolha = scanner.nextInt();
        while (escolha != 0) {
            if (escolha < 1 || escolha > voos.size()) {
                System.out.println("Voo inválido.");
            } else if (bilhete.adicionarVoo(voos.get(escolha - 1))) {
                System.out.println("Voo adicionado.");
            } else {
                System.out.println("Conexão inválida.");
            }
            System.out.println("Próximo voo (0 para finalizar): ");
            escolha = scanner.nextInt();
        }

        bilhetes.add(bilhete);
        System.out.println(bilhete);
    }

    public static void main(String[] args) {
        gerarRotas();

        int opcao = -1;
        while (opcao != 0) {
            mostrarMenu();
            opcao = scanner.nextInt();
            switch (opcao) {
                case 1 -> {
                    scanner.nextLine();
                    cadastrarCliente();
                }
                case 2 -> cadastrarVoo();
                case 3 -> procurarVoos();
                case 4 -> criarBilhete();
                case 5 -> {
                    scanner.nextLine();
                    comprarBilhete();
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}