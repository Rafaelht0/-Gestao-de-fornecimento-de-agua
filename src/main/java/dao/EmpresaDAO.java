package dao;

import exception.ConexaoException;
import model.CompanhiaEstadual;
import model.CooperativaComunitaria;
import model.EmpresaPrivada;
import model.FornecedorAgua;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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

}
