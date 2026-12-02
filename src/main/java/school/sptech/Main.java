package school.sptech;

import school.sptech.dao.PecaDAO;
import school.sptech.exceptions.DadosInvalidosException;
import school.sptech.exceptions.PecaNaoEncontradaException;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final PecaDAO PECA_DAO = new PecaDAO();
    private static final Closet CLOSET = new Closet("Closet Diary");

    public static void main(String[] args) {
        exibirCabecalhoInicial();

        Integer opcao = 0;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcaoInteira();

            if (opcao == null) {
                System.out.println("\n  ✧ Digite um número válido do menu, por favor. ✿");
                continue;
            }

            switch (opcao) {
                case 1 -> cadastrarPeca();
                case 2 -> listarGuardaRoupa();
                case 3 -> buscarPeca();
                case 4 -> exibirDespedida();
                default -> System.out.println("\n  ✧ Opção inválida! Escolha entre 1 e 4. ✿");
            }
        } while (!Integer.valueOf(4).equals(opcao));

        SCANNER.close();
    }

    private static void exibirCabecalhoInicial() {
        System.out.println();
        System.out.println("       ୨୧");
        System.out.println("   CLOSET DIARY");
        System.out.println("  *ੈ✩‧₊˚ ♡ ˚₊‧✩ੈ*");
        System.out.println();
        System.out.println("    YOUR DIGITAL WARDROBE");
        System.out.println();
        System.out.println("       ✧ . ✿ . ✧");
    }

    private static void exibirMenuPrincipal() {
        System.out.println();
        System.out.println("    ─── MENU PRINCIPAL ───");
        System.out.println();
        System.out.println("    ♡ 1. Cadastrar peça");
        System.out.println("    ♡ 2. Listar guarda-roupa");
        System.out.println("    ♡ 3. Buscar peça");
        System.out.println("    ♡ 4. Sair");
        System.out.println();
        System.out.println("    ──────────────────────");
        System.out.println();
        System.out.print("    Escolha uma opção: ");
    }

    private static void exibirSeparador(String titulo) {
        System.out.println();
        System.out.println("  ┄┄┄┄┄┄ ✿ " + titulo + " ✿ ┄┄┄┄┄┄");
    }

    private static void cadastrarPeca() {
        exibirSeparador("CADASTRAR NOVA PEÇA");
        System.out.println("  Escolha o tipo da peça:");
        System.out.println("    ♡ 1. Roupa");
        System.out.println("    ♡ 2. Calçado");
        System.out.println("    ♡ 3. Acessório");
        System.out.println("    ♡ 0. Voltar");
        System.out.print("  Opção: ");

        Integer tipo = lerOpcaoInteira();
        if (tipo == null || tipo < 0 || tipo > 3) {
            System.out.println("  ✧ Tipo de peça inválido. Cadastro cancelado.");
            return;
        }
        if (tipo == 0) {
            return;
        }

        System.out.println();
        System.out.println("  ⋆ Informações gerais da peça ⋆");
        String nome = lerTextoObrigatorio("  Nome da peça: ");
        String marca = lerTextoObrigatorio("  Marca: ");
        String cor = lerTextoObrigatorio("  Cor: ");
        String tamanho = lerTextoObrigatorio("  Tamanho: ");
        String material = lerTextoObrigatorio("  Material: ");
        String ocasiao = lerTextoObrigatorio("  Ocasião: ");

        Peca novaPeca = switch (tipo) {
            case 1 -> {
                System.out.println("\n  ⋆ Detalhes da roupa ⋆");
                String tipoManga = lerTextoObrigatorio("  Tipo de manga: ");
                String estampa = lerTextoObrigatorio("  Estampa: ");
                String comprimento = lerTextoObrigatorio("  Comprimento: ");
                yield new Roupa(null, nome, marca, cor, tamanho, material, ocasiao,
                        tipoManga, estampa, comprimento);
            }
            case 2 -> {
                System.out.println("\n  ⋆ Detalhes do calçado ⋆");
                Integer numeracao = lerInteiroPositivo("  Numeração: ");
                String tipoSalto = lerTextoObrigatorio("  Tipo de salto: ");
                String estilo = lerTextoObrigatorio("  Estilo: ");
                yield new Calcado(null, nome, marca, cor, tamanho, material, ocasiao,
                        numeracao, tipoSalto, estilo);
            }
            case 3 -> {
                System.out.println("\n  ⋆ Detalhes do acessório ⋆");
                String categoria = lerTextoObrigatorio("  Categoria: ");
                String fechamento = lerTextoObrigatorio("  Fechamento: ");
                yield new Acessorio(null, nome, marca, cor, tamanho, material, ocasiao,
                        categoria, fechamento);
            }
            default -> null;
        };

        try {
            CLOSET.adicionarPeca(novaPeca);
            PECA_DAO.cadastrar(novaPeca);
            System.out.println();
            System.out.println("  ୨୧ Peça cadastrada com sucesso no seu Closet Diary! ✿");
            System.out.println("  ✧ Registro salvo no banco com ID #" + novaPeca.getId() + ".");
        } catch (DadosInvalidosException e) {
            System.out.println("\n  ✧ Dados inválidos: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("\n  ✧ Não foi possível salvar no MySQL: " + e.getMessage());
        }
    }

    private static void listarGuardaRoupa() {
        exibirSeparador("MEU GUARDA-ROUPA");

        try {
            List<Peca> pecas = PECA_DAO.listarTodas();
            CLOSET.atualizarPecas(pecas);

            if (pecas.isEmpty()) {
                System.out.println("  ❀ Seu guarda-roupa ainda está vazio.");
                System.out.println("  ✧ Use a opção 1 para adicionar sua primeira peça!");
                return;
            }

            System.out.println("  ♡ Total: " + pecas.size()
                    + " | Roupas: " + CLOSET.getQuantidadeRoupas()
                    + " | Calçados: " + CLOSET.getQuantidadeCalcados()
                    + " | Acessórios: " + CLOSET.getQuantidadeAcessorios());
            System.out.println("  ┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");

            for (Peca peca : pecas) {
                peca.exibirDetalhes();
                System.out.println("  ....................................");
            }

            consultarDetalhesPorIdOpcional();
        } catch (SQLException e) {
            System.out.println("  ✧ Erro ao consultar o guarda-roupa no MySQL: " + e.getMessage());
        }
    }

    private static void buscarPeca() {
        exibirSeparador("BUSCAR PEÇA");
        String termo = lerTextoObrigatorio("  Digite o nome da peça para buscar: ");

        try {
            List<Peca> encontradas = PECA_DAO.buscarPorNome(termo);

            if (encontradas.isEmpty()) {
                System.out.println("\n  ❀ Nenhuma peça encontrada com \"" + termo + "\".");
                return;
            }

            System.out.println("\n  ୨୧ Peças encontradas (" + encontradas.size() + ") ✿");
            System.out.println("  ┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            for (Peca peca : encontradas) {
                peca.exibirDetalhes();
                System.out.println("  ....................................");
            }
        } catch (SQLException e) {
            System.out.println("\n  ✧ Erro ao buscar no MySQL: " + e.getMessage());
        }
    }

    private static void consultarDetalhesPorIdOpcional() {
        System.out.print("  Digite o ID da peça para ver detalhes (ou 0 para voltar): ");
        Integer id = lerOpcaoInteira();
        if (id == null || id <= 0) {
            return;
        }

        try {
            Peca peca = PECA_DAO.buscarPorId(id);
            exibirSeparador("DETALHES DA PEÇA #" + id);
            peca.exibirDetalhes();
            System.out.println("  ┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
        } catch (PecaNaoEncontradaException | DadosInvalidosException e) {
            System.out.println("  ❀ " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("  ✧ Erro ao consultar detalhes no MySQL: " + e.getMessage());
        }
    }

    private static void exibirDespedida() {
        System.out.println();
        System.out.println("  ✧ Até logo! Seu Closet Diary estará te esperando. ୨୧");
        System.out.println("  *ੈ✩‧₊˚ ♡ ˚₊‧✩ੈ*");
    }

    private static Integer lerOpcaoInteira() {
        String entrada = SCANNER.nextLine().trim();
        if (entrada.isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static String lerTextoObrigatorio(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = SCANNER.nextLine().trim();
            if (!texto.isBlank()) {
                return texto;
            }
            System.out.println("  ✧ Este campo é obrigatório. Tente novamente. ✿");
        }
    }

    private static Integer lerInteiroPositivo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String entrada = SCANNER.nextLine().trim();
            try {
                Integer numero = Integer.parseInt(entrada);
                if (numero > 0) {
                    return numero;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("  ✧ Informe um número inteiro positivo válido. ✿");
        }
    }
}
