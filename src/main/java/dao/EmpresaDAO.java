package dao;

import exception.ConexaoException;
import model.CompanhiaEstadual;
import model.CooperativaComunitaria;
import model.EmpresaPrivada;
import model.FornecedorAgua;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmpresaDAO {
    public void cadastrar(FornecedorAgua empresa) throws ConexaoException, SQLException {
        String sql = "INSERT INTO EMPRESA "
                + "(nome, cnpj, telefone, email, endereco, regiao, tipo_empresa, captado, reservado, distribuido) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empresa.getNome());
            ps.setString(2, empresa.getCnpj());
            ps.setString(3, empresa.getContato());
            ps.setString(4, empresa.getEmail());
            ps.setString(5, empresa.getEndereco());
            ps.setString(6, empresa.getLocalizacao());
            ps.setString(7, tipoDe(empresa));
            ps.setDouble(8, empresa.getCaptado());
            ps.setDouble(9, empresa.getReservado());
            ps.setDouble(10, empresa.getDistribuido());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw erroCrud("cadastrar o fornecedor", e);
        }
    }

    public List<FornecedorAgua> listarTodas() throws ConexaoException, SQLException {
        String sql = "SELECT * FROM empresa ORDER BY nome";
        List<FornecedorAgua> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montarEmpresa(rs));
            }
        } catch (SQLException e) {
            throw erroCrud("listar os fornecedores", e);
        }
        return lista;
    }


    public FornecedorAgua buscarPorCnpj(String cnpj) throws ConexaoException, SQLException {
        String sql = "SELECT * FROM empresa WHERE cnpj = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cnpj);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarEmpresa(rs);
                }
            }
        } catch (SQLException e) {
            throw erroCrud("buscar o fornecedor", e);
        }
        return null;
    }

    public boolean emailExiste(String email) throws ConexaoException, SQLException {
        String sql = "SELECT 1 FROM empresa WHERE email = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw erroCrud("verificar o e-mail", e);
        }
    }


    public List<FornecedorAgua> listarPorRegiao(String regiao) throws ConexaoException, SQLException {
        String sql = "SELECT * FROM empresa WHERE regiao = ? ORDER BY nome";
        List<FornecedorAgua> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, regiao);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarEmpresa(rs));
                }
            }
        } catch (SQLException e) {
            throw erroCrud("listar os fornecedores por região", e);
        }
        return lista;
    }


    public boolean atualizar(FornecedorAgua empresa) throws ConexaoException, SQLException {
        String sql = "UPDATE empresa SET nome = ?, telefone = ?, email = ?, endereco = ?, regiao = ?, "
                + "tipo_empresa = ?, captado = ?, reservado = ?, distribuido = ? WHERE cnpj = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empresa.getNome());
            ps.setString(2, empresa.getContato());
            ps.setString(3, empresa.getEmail());
            ps.setString(4, empresa.getEndereco());
            ps.setString(5, empresa.getLocalizacao());
            ps.setString(6, tipoDe(empresa));
            ps.setDouble(7, empresa.getCaptado());
            ps.setDouble(8, empresa.getReservado());
            ps.setDouble(9, empresa.getDistribuido());
            ps.setString(10, empresa.getCnpj());

            int linhas = ps.executeUpdate();
            return linhas > 0;
        } catch (SQLException e) {
            throw erroCrud("atualizar o fornecedor", e);
        }
    }


    public boolean excluir(String cnpj) throws ConexaoException, SQLException {
        String sql = "DELETE FROM empresa WHERE cnpj = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cnpj);

            int linhas = ps.executeUpdate();
            return linhas > 0;
        } catch (SQLException e) {
            throw erroCrud("excluir o fornecedor", e);
        }
    }

    private SQLException erroCrud(String operacao, SQLException causa) {
        return new SQLException(
                "Não foi possível " + operacao + ". Verifique os dados e o banco de dados.",
                causa.getSQLState(),
                causa.getErrorCode(),
                causa
        );
    }

    private String tipoDe(FornecedorAgua empresa) {
        if (empresa instanceof CompanhiaEstadual) {
            return "Estadual";
        } else if (empresa instanceof  EmpresaPrivada) {
            return "Privada";
        } else if (empresa instanceof CooperativaComunitaria) {
            return "Cooperativa";
        }
        throw new IllegalArgumentException("Tipo de empresa desconhecido.");
    }

    private FornecedorAgua montarEmpresa(ResultSet rs) throws SQLException {
        String nome = rs.getString("nome");
        String cnpj = rs.getString("cnpj");
        String contato = rs.getString("telefone");
        String email = rs.getString("email");
        String endereco = rs.getString("endereco");
        String regiao = rs.getString("regiao");
        String tipo = rs.getString("tipo_empresa");

        FornecedorAgua empresa;
        if (tipo.equals("Estadual")) {
            empresa = new CompanhiaEstadual(nome, cnpj, contato, email, endereco, regiao);
        } else if (tipo.equals("Privada")) {
            empresa = new EmpresaPrivada(nome, cnpj, contato, email, endereco, regiao);
        } else if (tipo.equals("Cooperativa")) {
            empresa = new CooperativaComunitaria(nome, cnpj, contato, email, endereco, regiao);
        } else {
            throw new SQLException("Tipo desconhecido no banco: " + tipo);
        }
        empresa.restaurarVolumes(
                rs.getDouble("captado"),
                rs.getDouble("reservado"),
                rs.getDouble("distribuido")
        );
        return empresa;
    }

}
