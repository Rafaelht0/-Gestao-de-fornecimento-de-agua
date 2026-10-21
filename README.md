# Gestão de Fornecimento de Água — Pernambuco

Sistema CRUD em Java com banco de dados PostgreSQL para gerenciar as empresas fornecedoras de água que atuam no estado de Pernambuco. Projeto acadêmico de Programação Orientada a Objetos.

> **Status:** em desenvolvimento. A apresentação prática será em 04/11.

## Sobre o projeto

Pernambuco tem distribuição de água desigual entre as regiões: o Sertão e o Agreste sofrem com escassez recorrente, enquanto a Região Metropolitana do Recife concentra boa parte da infraestrutura. O sistema ajuda a mapear **quais empresas atuam em quais regiões** e a acompanhar o desempenho de cada uma, apontando regiões sem fornecedor cadastrado.

Cada empresa tem nome, CNPJ, telefone, e-mail, endereço, região, tipo e três volumes (captado, reservado e distribuído), e um ciclo operacional com quatro comportamentos:

| Etapa | O que representa |
|---|---|
| Captação | obter água na fonte (poço, rio, açude, barragem) |
| Reserva | armazenar a água em reservatórios |
| Distribuição | entregar a água às localidades atendidas |
| Avaliação | medir o desempenho (volume, regularidade e cobertura) |

## Conceitos de POO aplicados

- **CRUD completo** (cadastrar, listar, atualizar e excluir) com persistência no PostgreSQL via JDBC.
- **Encapsulamento:** atributos privados com getters e setters.
- **Interface e herança:** a interface `IFornecedorAgua` define captação, reserva, distribuição e avaliação, e uma classe base reúne os dados comuns.
- **Polimorfismo:** `CompanhiaEstadual`, `EmpresaPrivada` e `CooperativaComunitaria` implementam cada etapa de forma diferente.
- **Tratamento de exceções:** erros de conexão, CNPJ inválido ou duplicado e operações inválidas (como distribuir mais do que o reservado) mostram mensagens claras, sem derrubar o sistema.

## Tecnologias

- Java 21
- Maven
- PostgreSQL 16
- Driver JDBC `org.postgresql:postgresql`

## Estrutura do projeto

```
.
├── Sql/
│   └── schema.sql                  # script de criação da tabela
├── src/main/java/
│   ├── model/                      # classes de domínio
│   ├── dao/                        # acesso ao banco (inclui ConexaoBanco)
│   ├── service/                    # regras de negócio
│   ├── exception/                  # exceções personalizadas
│   └── view/                       # menu / interface com o usuário
├── config.properties.example       # modelo da configuração do banco
└── pom.xml
```

## Como executar

### 1. Pré-requisitos
- JDK 21 ou superior
- PostgreSQL 16 instalado e rodando
- Maven (o IntelliJ IDEA já traz um embutido)

### 2. Criar o banco
No pgAdmin (ou no `psql`), crie um banco de dados vazio, por exemplo `gestao_agua`, e execute o script `Sql/schema.sql` dentro dele.

### 3. Configurar a conexão
Copie o modelo e preencha com os dados do seu PostgreSQL:

```bash
cp config.properties.example config.properties
```

```properties
url=jdbc:postgresql://localhost:5432/gestao_agua
usuario=postgres
senha=SUA_SENHA
```

O `config.properties` está no `.gitignore` e **não vai para o repositório**, porque cada pessoa usa a própria senha.

### 4. Baixar as dependências e abrir
Abra a pasta no IntelliJ IDEA (ele reconhece o `pom.xml`) ou, pelo terminal:

```bash
mvn compile
```

## Banco de dados

A tabela `empresa` tem as seguintes regras de integridade:

- `cnpj` e `email` únicos, sem repetição entre empresas;
- `regiao` limitada a: Sertão, Agreste, Zona da Mata e Região Metropolitana;
- `tipo_empresa` limitado a: Estadual, Privada e Cooperativa;
- volumes `captado`, `reservado` e `distribuido` começam em zero e não aceitam valores negativos.

## Equipe

- Helton Rafael Ferreira da Silva
- Ryan Gabriel da Silva Guerra

## Licença

Projeto acadêmico, sem fins comerciais.