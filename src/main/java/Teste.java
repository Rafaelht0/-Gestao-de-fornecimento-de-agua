import dao.EmpresaDAO;
import exception.ConexaoException;
import model.EmpresaPrivada;
import model.FornecedorAgua;

import java.sql.SQLException;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        EmpresaDAO dao = new EmpresaDAO();
        try {
            System.out.println("--- Listar todas ---");
            List<FornecedorAgua> empresas = dao.listarTodas();
            for (FornecedorAgua emp : empresas) {
                System.out.println(emp.getNome() + " | " + emp.getClass().getSimpleName());
                System.out.println("   " + emp.avaliar());
            }

            System.out.println("--- Buscar por CNPJ ---");
            FornecedorAgua achada = dao.buscarPorCnpj("12345678000288");
            System.out.println("Achada: " + (achada == null ? "nao encontrada" : achada.getNome()));

            FornecedorAgua inexistente = dao.buscarPorCnpj("99999999999999");
            System.out.println("Inexistente: " + (inexistente == null ? "nao encontrada" : inexistente.getNome()));

            System.out.println("--- Agreste ---");
            for (FornecedorAgua emp : dao.listarPorRegiao("Agreste")) {
                System.out.println(emp.getNome());
            }

            System.out.println("--- Zona da Mata ---");
            List<FornecedorAgua> zona = dao.listarPorRegiao("Zona da Mata");
            System.out.println(zona.isEmpty() ? "Nenhuma empresa cadastrada" : zona.size() + " empresa(s)");

            System.out.println("--- Atualizar ---");
            FornecedorAgua novo = new EmpresaPrivada("Aguas do Sertao ATUALIZADA", "12345678000199", "81900001111", "Sertão");
            novo.captar(1000);
            novo.reservar(400);
            System.out.println("Atualizou existente? " + dao.atualizar(novo));

            FornecedorAgua fantasma = new EmpresaPrivada("Fantasma", "99999999999999", "81900001111", "Sertão");
            System.out.println("Atualizou inexistente? " + dao.atualizar(fantasma));

            System.out.println("--- Excluir ---");
            dao.cadastrar(new EmpresaPrivada("Para Excluir", "11111111000111", "81900002222", "Sertão"));
            System.out.println("Excluiu existente? " + dao.excluir("11111111000111"));
            System.out.println("Excluiu inexistente? " + dao.excluir("11111111000111"));
        } catch (ConexaoException | SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }
}
