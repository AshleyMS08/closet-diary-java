# ୨୧ Closet Diary — Your Digital Wardrobe ✿

Sistema acadêmico de gerenciamento de guarda-roupa pessoal desenvolvido em **Java**, aplicando **Programação Orientada a Objetos (POO)**, **Herança**, **Polimorfismo**, **Exceções customizadas** e **integração com banco de dados MySQL via JDBC**, com interface CLI delicada inspirada na estética *coquette*.

---

## ✿ Funcionalidades

- **Cadastrar peça:** permite escolher entre **Roupa**, **Calçado** ou **Acessório**, solicitando os atributos comuns e os atributos específicos de cada subclasse, com validação básica e persistência no MySQL.
- **Listar guarda-roupa:** consulta todas as peças salvas no banco de dados, exibe o resumo de quantidades por tipo e lista os itens de forma organizada e legível.
- **Consultar detalhes de uma peça:** permite consultar uma peça específica pelo `id` diretamente no banco de dados.
- **Buscar peça por nome:** pesquisa peças no MySQL utilizando busca *case-insensitive* (`LOWER(nome) LIKE LOWER(?)`).

---

## ❀ Estrutura de Classes e Herança

O projeto segue uma hierarquia orientada a objetos com classe base abstrata, subclasses especializadas, classe gerenciadora, exceções *unchecked* e camada DAO:

- `Peca` *(abstrata)* — atributos comuns: `id`, `nome`, `marca`, `cor`, `tamanho`, `material`, `ocasiao` e métodos abstratos `getTipo()`, `buscar(String query)` e `getDetalhesEspecificos()`.
  - `Roupa` *(herda de `Peca`)* — atributos específicos: `tipoManga`, `estampa`, `comprimento`.
  - `Calcado` *(herda de `Peca`)* — atributos específicos: `numeracao`, `tipoSalto`, `estilo`.
  - `Acessorio` *(herda de `Peca`)* — atributos específicos: `categoria`, `fechamento`.
- `Closet` — gerencia a coleção polimórfica `List<Peca>`, valida regras de entrada e contabiliza peças por tipo utilizando `instanceof`.
- `DadosInvalidosException` e `PecaNaoEncontradaException` — exceções *unchecked* em `school.sptech.exceptions`.
- `ConexaoBD` e `PecaDAO` — camada JDBC em `school.sptech.dao` responsável pela conexão e persistência das subclasses na tabela `peca`.

### Diagrama de Classes UML

![Diagrama de Classes UML — Closet Diary](docs/diagrama-classes.png)

---

## ✧ Estrutura do Repositório

```text
closet-diary-java/
├── .gitignore
├── pom.xml
├── README.md
├── database/
│   └── closet_diary.sql
├── docs/
│   └── diagrama-classes.png
└── src/
    └── main/
        └── java/
            └── school/
                └── sptech/
                    ├── Acessorio.java
                    ├── Calcado.java
                    ├── Closet.java
                    ├── Main.java
                    ├── Peca.java
                    ├── Roupa.java
                    ├── dao/
                    │   ├── ConexaoBD.java
                    │   └── PecaDAO.java
                    └── exceptions/
                        ├── DadosInvalidosException.java
                        └── PecaNaoEncontradaException.java
```

---

## ♡ Tecnologias Utilizadas

- **Java 21** (tipos *wrapper*, encapsulamento, herança e polimorfismo)
- **Maven** (`pom.xml` configurado para Java 21 e UTF-8)
- **MySQL Server 8.0+**
- **MySQL Connector/J** (`com.mysql:mysql-connector-j:8.3.0`)

---

## ⋆ Como Configurar e Executar

### 1. Criar o banco de dados no MySQL

Execute o script [`database/closet_diary.sql`](database/closet_diary.sql) no MySQL Workbench ou pelo terminal do MySQL:

```sql
SOURCE database/closet_diary.sql;
```

Isso criará o banco `closet_diary` e a tabela `peca` com a coluna discriminadora `tipo` (`ROUPA`, `CALCADO`, `ACESSORIO`).

### 2. Configurar as credenciais de acesso

A classe [`ConexaoBD`](src/main/java/school/sptech/dao/ConexaoBD.java) lê as configurações pelas variáveis de ambiente abaixo (ou usa os valores padrão locais se não definidas):

- `CLOSET_DB_URL` *(padrão: `jdbc:mysql://localhost:3306/closet_diary?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo`)*
- `CLOSET_DB_USER` *(padrão: `root`)*
- `CLOSET_DB_PASSWORD` *(padrão: vazio)*

Exemplo no PowerShell antes de executar:

```powershell
$env:CLOSET_DB_USER = "seu_usuario"
$env:CLOSET_DB_PASSWORD = "sua_senha"
```

### 3. Executar o projeto

#### Opção A — IntelliJ IDEA / Maven
1. Abra a pasta `closet-diary-java` como projeto Maven no IntelliJ IDEA.
2. Aguarde o download da dependência `mysql-connector-j`.
3. Configure as variáveis de ambiente (se necessário) na *Run Configuration* da classe `school.sptech.Main`.
4. Execute `Main.main()`.

#### Opção B — Terminal com `javac` e `java` (Java 21)

No diretório raiz do repositório (substituindo o caminho do `.jar` caso esteja em outro local):

```powershell
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
New-Item -ItemType Directory -Force -Path target\classes | Out-Null
javac -encoding UTF-8 -cp "$env:USERPROFILE\.m2\repository\com\mysql\mysql-connector-j\8.3.0\mysql-connector-j-8.3.0.jar" -d target\classes (Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName })
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "target\classes;$env:USERPROFILE\.m2\repository\com\mysql\mysql-connector-j\8.3.0\mysql-connector-j-8.3.0.jar" school.sptech.Main
```

---

## ✿ Exemplo da Interface CLI

```text
       ୨୧
   CLOSET DIARY
  *ੈ✩‧₊˚ ♡ ˚₊‧✩ੈ*

    YOUR DIGITAL WARDROBE

       ✧ . ✿ . ✧

    ─── MENU PRINCIPAL ───

    ♡ 1. Cadastrar peça
    ♡ 2. Listar guarda-roupa
    ♡ 3. Buscar peça
    ♡ 4. Sair

    ──────────────────────

    Escolha uma opção:
```
