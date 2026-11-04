package view;

import dao.EmpresaDAO;
import exception.ConexaoException;
import exception.OperacaoInvalidaException;
import model.CompanhiaEstadual;
import model.CooperativaComunitaria;
import model.EmpresaPrivada;
import model.FornecedorAgua;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner entrada = new Scanner(System.in);
    private final EmpresaDAO dao = new EmpresaDAO();

    public static void main(String[] args) {
        new MenuPrincipal().executar();
    }

    private void executar() {
        String opcao;

        do {
            mostrarMenu();
            opcao = entrada.nextLine();

            switch (opcao) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> atualizar();
                case "4" -> excluir();
                case "5" -> listarPorRegiao();
                case "6" -> avaliar();
                case "7" -> operarVolumes();
                case "8" -> panorama();
                case "0" -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opcao invalida.");
            }
        } while (!opcao.equals("0"));
    }

    private void mostrarMenu() {
        System.out.println("\n--- Gestao de Fornecimento de Agua ---");
        System.out.println("1 - Cadastrar fornecedor");
        System.out.println("2 - Listar fornecedores");
        System.out.println("3 - Atualizar fornecedor");
        System.out.println("4 - Excluir fornecedor");
        System.out.println("5 - Listar por regiao");
        System.out.println("6 - Avaliar fornecedores");
        System.out.println("7 - Captar, reservar ou distribuir agua");
        System.out.println("8 - Panorama por regiao");
        System.out.println("0 - Sair");
        System.out.print("Opcao: ");
    }

    private void cadastrar() {
        try {
            dao.cadastrar(lerFornecedor());
            System.out.println("Fornecedor cadastrado com sucesso.");
        } catch (ConexaoException e) {
            System.out.println("Erro de conexao: " + e.getMessage());
        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                System.out.println("CNPJ ou e-mail ja cadastrado.");
            } else {
                System.out.println("Erro ao cadastrar: " + e.getMessage());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Dados invalidos: " + e.getMessage());
        }
    }

    private void listar() {
        try {
            mostrarFornecedores(dao.listarTodas());
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
    }

    private void atualizar() {
        try {
            FornecedorAgua fornecedor = dao.buscarPorCnpj(lerCnpj());

            if (fornecedor == null) {
                System.out.println("Fornecedor nao encontrado.");
                return;
            }

            fornecedor.setNome(lerNome());
            fornecedor.setContato(lerTelefone());
            fornecedor.setEmail(lerEmail());
            fornecedor.setEndereco(lerEndereco());
            fornecedor.setLocalizacao(lerRegiao());

            dao.atualizar(fornecedor);
            System.out.println("Fornecedor atualizado com sucesso.");
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Dados invalidos: " + e.getMessage());
        }
    }

    private void excluir() {
        try {
            String cnpj = lerCnpj();
            FornecedorAgua fornecedor = dao.buscarPorCnpj(cnpj);

            if (fornecedor == null) {
                System.out.println("Fornecedor nao encontrado.");
                return;
            }

            System.out.print("Excluir " + fornecedor.getNome() + "? (S/N): ");
            String resposta = entrada.nextLine().trim();

            if (!resposta.equalsIgnoreCase("S")) {
                System.out.println("Exclusao cancelada.");
                return;
            }

            dao.excluir(cnpj);
            System.out.println("Fornecedor excluido com sucesso.");
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao excluir: " + e.getMessage());
        }
    }

    private void listarPorRegiao() {
        try {
            mostrarFornecedores(dao.listarPorRegiao(lerRegiao()));
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }
    }

    private void panorama() {
        String[] regioes = {"Sertão", "Agreste", "Zona da Mata", "Região Metropolitana"};

        try {
            System.out.println("\n--- Panorama por regiao ---");
            for (String regiao : regioes) {
                List<FornecedorAgua> lista = dao.listarPorRegiao(regiao);

                if (lista.isEmpty()) {
                    System.out.println(regiao + ": SEM FORNECEDOR CADASTRADO");
                } else {
                    System.out.println(regiao + ": " + lista.size() + " fornecedor(es)");
                }
            }
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao consultar regioes: " + e.getMessage());
        }
    }

    private void avaliar() {
        try {
            for (FornecedorAgua fornecedor : dao.listarTodas()) {
                System.out.println(fornecedor.avaliar());
            }
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao avaliar: " + e.getMessage());
        }
    }

    private void operarVolumes() {
        try {
            FornecedorAgua fornecedor = dao.buscarPorCnpj(lerCnpj());

            if (fornecedor == null) {
                System.out.println("Fornecedor nao encontrado.");
                return;
            }

            System.out.println("1 - Captar");
            System.out.println("2 - Reservar");
            System.out.println("3 - Distribuir");
            String operacao = lerOpcao("Operacao", "Opcao invalida.");
            double volume = lerVolume();

            switch (operacao) {
                case "1" -> fornecedor.captar(volume);
                case "2" -> fornecedor.reservar(volume);
                case "3" -> fornecedor.distribuir(volume);
                default -> throw new OperacaoInvalidaException("Operacao invalida.");
            }

            dao.atualizar(fornecedor);
            System.out.println("Operacao salva com sucesso.");
            System.out.println("Captado: " + fornecedor.getCaptado());
            System.out.println("Reservado: " + fornecedor.getReservado());
            System.out.println("Distribuido: " + fornecedor.getDistribuido());
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro ao salvar operacao: " + e.getMessage());
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operacao invalida: " + e.getMessage());
        }
    }

    private FornecedorAgua lerFornecedor() throws ConexaoException, SQLException  {
        String tipo = lerOpcao("Tipo (1-Estadual, 2-Privada, 3-Cooperativa)", "Tipo invalido.");
        String nome = lerNome();
        String cnpj = lerCnpjNovo();
        String telefone = lerTelefone();
        String email = lerEmailNovo();
        String endereco = lerEndereco();
        String regiao = lerRegiao();


        return switch (tipo) {
            case "1" -> new CompanhiaEstadual(nome, cnpj, telefone, email, endereco, regiao);
            case "2" -> new EmpresaPrivada(nome, cnpj, telefone, email, endereco, regiao);
            case "3" -> new CooperativaComunitaria(nome, cnpj, telefone, email, endereco, regiao);
            default -> throw new IllegalArgumentException("Tipo de fornecedor invalido.");
        };
    }

    private String lerCampo(String nome, String formato, String mensagemErro) {
        while (true) {
            System.out.print(nome + ": ");
            String valor = entrada.nextLine().trim();

            if (valor.matches(formato)) {
                return valor;
            }

            System.out.println(mensagemErro);
        }
    }

    private String lerOpcao(String nome, String mensagemErro) {
        return lerCampo(nome, "[123]", mensagemErro);
    }

    private String lerNome() {
        return lerCampo("Nome", "[\\p{L} ]{1,50}", "Use apenas letras.");
    }

    private String lerCnpj() {
        return lerCampo("CNPJ", "(?!([0-9])\\1{13}$)\\d{14}", "Informe 14 numeros validos.");
    }

    private String lerCnpjNovo() throws ConexaoException, SQLException {
        while (true) {
            String cnpj = lerCnpj();

            if (dao.buscarPorCnpj(cnpj) == null) {
                return cnpj;
            }

            System.out.println("CNPJ ja cadastrado. Informe outro.");
        }
    }

    private String lerEmailNovo() throws ConexaoException, SQLException {
        while (true) {
            String email = lerEmail();

            if (email.isEmpty() || !dao.emailExiste(email)) {
                return email;
            }

            System.out.println("E-mail ja cadastrado. Informe outro.");
        }
    }

    private String lerTelefone() {
        return lerCampo("Telefone", "\\d{1,15}", "Use apenas numeros.");
    }

    private String lerEmail() {
        return lerCampo("Email", "|[^\\s@]+@[^\\s@]+\\.[^\\s@]+", "Email invalido.");
    }

    private String lerEndereco() {
        return lerCampo("Endereco", "(?=(?:.*\\p{L}){3}).{5,50}",
                "Informe um endereco valido (ex: Rua das Flores, 123).");
    }

    private double lerVolume() {
        while (true) {
            System.out.print("Volume: ");
            try {
                double volume = Double.parseDouble(entrada.nextLine().replace(',', '.'));
                if (Double.isFinite(volume) && volume > 0) {
                    return volume;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Informe um volume maior que zero.");
        }
    }

    private String lerRegiao() {
        while (true) {
            System.out.print("Regiao (Sertao, Agreste, Zona da Mata ou Regiao Metropolitana): ");
            String regiao = entrada.nextLine().trim().toLowerCase();

            switch (regiao) {
                case "sertao", "sertão" -> {
                    return "Sertão";
                }
                case "agreste" -> {
                    return "Agreste";
                }
                case "zona da mata" -> {
                    return "Zona da Mata";
                }
                case "regiao metropolitana", "região metropolitana" -> {
                    return "Região Metropolitana";
                }
                default -> System.out.println("Regiao invalida.");
            }
        }
    }

    private void mostrarFornecedores(List<FornecedorAgua> fornecedores) {
        if (fornecedores.isEmpty()) {
            System.out.println("Nenhum fornecedor encontrado.");
            return;
        }

        for (FornecedorAgua fornecedor : fornecedores) {
            System.out.println(fornecedor.getNome() + " | "
                    + fornecedor.getCnpj() + " | "
                    + fornecedor.getEndereco() + " | "
                    + fornecedor.getLocalizacao());
        }
    }
}
