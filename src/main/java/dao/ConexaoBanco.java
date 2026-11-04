package dao;

import exception.ConexaoException;
import java.io.FileReader;              // lê um arquivo de texto
import java.io.IOException;             // erro de leitura de arquivo (ex.: arquivo não existe)
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;             // representa a conexão aberta com o banco
import java.sql.DriverManager;          // "fábrica" que abre conexões JDBC
import java.sql.SQLException;           // erro de banco (senha errada, servidor parado...)
import java.util.Properties;


public class ConexaoBanco {
    private static final String ARQUIVO_CONFIG = "config.properties";
    private static final Path CAMINHO_CONFIG = Path.of(ARQUIVO_CONFIG);

    public static Connection getConexao() throws ConexaoException {
        Properties config = new Properties();

        if (!Files.isRegularFile(CAMINHO_CONFIG)) {
            throw new ConexaoException(
                    "O arquivo config.properties não foi encontrado. Copie o config.properties.example "
                            + "e preencha com os seus dados."
            );
        }

        try (FileReader leitor = new FileReader(ARQUIVO_CONFIG)){
            config.load(leitor);
            String url = obterPropriedadeObrigatoria(config, "url");
            String usuario = obterPropriedadeObrigatoria(config, "usuario");
            String senha = obterPropriedadeObrigatoria(config, "senha");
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

    private static String obterPropriedadeObrigatoria(Properties config, String nome)
            throws ConexaoException {
        String valor = config.getProperty(nome);

        if (valor == null || valor.isBlank()) {
            throw new ConexaoException(
                    "A propriedade '" + nome + "' deve ser preenchida no config.properties."
            );
        }

        return valor;
    }
}
