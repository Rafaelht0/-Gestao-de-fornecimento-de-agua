package dao;

import exception.ConexaoException;
import java.io.FileReader;              // lê um arquivo de texto
import java.io.IOException;             // erro de leitura de arquivo (ex.: arquivo não existe)
import java.sql.Connection;             // representa a conexão aberta com o banco
import java.sql.DriverManager;          // "fábrica" que abre conexões JDBC
import java.sql.SQLException;           // erro de banco (senha errada, servidor parado...)
import java.util.Properties;


public class ConexaoBanco {
    private static final String ARQUIVO_CONFIG = "config.properties";

    public static Connection getConexao() throws ConexaoException {
        Properties config = new Properties();
        try (FileReader leitor = new FileReader(ARQUIVO_CONFIG)){
            config.load(leitor);
            String url = config.getProperty("url");
            String usuario = config.getProperty("usuario");
            String senha = config.getProperty("senha");
            return DriverManager.getConnection(url, usuario, senha);

        } catch (IOException e) {
            throw new ConexaoException(
                    "Não foi possível ler o config.properties. Copie o config.properties.example, "
                            + "renomeie e preencha com os seus dados.", e);

        } catch (SQLException e) {
            throw new ConexaoException(
                    "Não foi possível conectar ao banco. Verifique se o PostgreSQL está rodando "
                            + "e se a url, o usuário e a senha estão corretos no config.properties.", e);
        }
    }
}
