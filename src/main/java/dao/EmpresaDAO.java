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
                + "(nome, cnpj, telefone, regiao, tipo_empresa, captado, reservado, distribuido) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empresa.getNome());
            ps.setString(2, empresa.getCnpj());
            ps.setString(3, empresa.getContato());
            ps.setString(4, empresa.getLocalizacao());
            ps.setString(5, tipoDe(empresa));
            ps.setDouble(6, empresa.getCaptado());
            ps.setDouble(7, empresa.getReservado());
            ps.setDouble(8, empresa.getDistribuido());

            ps.executeUpdate();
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
        }
        return null;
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
        }
        return lista;
    }


    public boolean atualizar(FornecedorAgua empresa) throws ConexaoException, SQLException {
        String sql = "UPDATE empresa SET nome = ?, telefone = ?, regiao = ?, tipo_empresa = ?, "
                + "captado = ?, reservado = ?, distribuido = ? "
                + "WHERE cnpj = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empresa.getNome());
            ps.setString(2, empresa.getContato());
            ps.setString(3, empresa.getLocalizacao());
            ps.setString(4, tipoDe(empresa));
            ps.setDouble(5, empresa.getCaptado());
            ps.setDouble(6, empresa.getReservado());
            ps.setDouble(7, empresa.getDistribuido());
            ps.setString(8, empresa.getCnpj());

            int linhas = ps.executeUpdate();
            return linhas > 0;
        }
    }


    public boolean excluir(String cnpj) throws ConexaoException, SQLException {
        String sql = "DELETE FROM empresa WHERE cnpj = ?";

        try (Connection conn = ConexaoBanco.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cnpj);

            int linhas = ps.executeUpdate();
            return linhas > 0;
        }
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
        String regiao = rs.getString("regiao");
        String tipo = rs.getString("tipo_empresa");

        FornecedorAgua empresa;
        if (tipo.equals("Estadual")) {
            empresa = new CompanhiaEstadual(nome, cnpj, contato, regiao);
        } else if (tipo.equals("Privada")) {
            empresa = new EmpresaPrivada(nome, cnpj, contato, regiao);
        } else if (tipo.equals("Cooperativa")) {
            empresa = new CooperativaComunitaria(nome, cnpj, contato, regiao);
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
