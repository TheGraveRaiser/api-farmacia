API Farmácia — Projeto integrador (Programação para Internet II)

IFPI Campus Corrente | ADS (Turma MIV, noite) | Professor Misael Costa Júnior

Integrantes da dupla: preencher com os nomes

1. Sobre o projeto

API REST para o controle de estoque de uma farmácia. Ela permite cadastrar, listar, consultar, atualizar e excluir medicamentos, com os dados salvos em um banco PostgreSQL. Este back-end será a base da interface em React das próximas aulas.

Tecnologias: Java 21+, Spring Boot 3.5, Spring Web, Spring Data JPA (Hibernate), PostgreSQL e Maven.

2. Entidade e atributos

Entidade: Medicamento | Tabela: medicamentos | Recurso da API: /medicamentos

Atributo	Tipo Java	Descrição
id	Long	Identificador, gerado automaticamente pelo banco
nome	String	Nome do medicamento
descricao	String	Descrição ou indicação
preco	BigDecimal	Preço de venda
quantidadeEstoque	Integer	Quantidade disponível em estoque
dataValidade	LocalDate	Data de validade (formato AAAA-MM-DD)
3. Estrutura do código
src/main/java/br/edu/ifpi/projeto
├── controller   MedicamentoController   (endpoints HTTP)
├── model        Medicamento             (entidade JPA)
├── repository   MedicamentoRepository   (acesso ao banco)
├── service      MedicamentoService      (regras de negócio)
└── ApiProjetoApplication                (classe principal)
4. Como executar
Pré-requisitos

Java 21 ou superior, Maven, PostgreSQL, pgAdmin, IntelliJ IDEA e Postman.

Passo a passo
Crie o banco no pgAdmin (Databases > Create > Database) ou execute:
sql
CREATE DATABASE farmacia;
Configure o arquivo src/main/resources/application.properties:
properties
spring.application.name=api-projeto-base
spring.datasource.url=jdbc:postgresql://localhost:5432/farmacia
spring.datasource.username=${DB_USER:postgres}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8081
Defina a senha do banco como variável de ambiente, sem gravá-la no código.
No IntelliJ: Run > Edit Configurations > Environment variables e adicione DB_PASSWORD=sua_senha.
Ou, no terminal do Windows (cmd): set DB_PASSWORD=sua_senha
Execute a classe ApiProjetoApplication pelo IntelliJ, ou, na raiz do projeto:
mvn clean compile
mvn spring-boot:run
Aguarde o log Started ApiProjetoApplication. A API fica em http://localhost:8081. A tabela medicamentos é criada automaticamente pelo Hibernate.

Importante: não publique a senha do banco no GitHub. Se a porta 8081 estiver ocupada, altere server.port no application.properties.

5. Endpoints

Base: http://localhost:8081/medicamentos

Req.	Método e rota	Descrição	Respostas
RF01	POST /medicamentos	Cadastra um medicamento	201 Created
RF02	GET /medicamentos	Lista todos	200 OK
RF03	GET /medicamentos/{id}	Consulta por ID	200 OK ou 404 Not Found
RF04	PUT /medicamentos/{id}	Atualiza por ID	200 OK ou 404 Not Found
RF05	DELETE /medicamentos/{id}	Exclui por ID	204 No Content ou 404 Not Found
RF06	GET /medicamentos/busca?nome=dip	Busca por nome (parcial, sem diferenciar maiúsculas)	200 OK
RF06	GET /medicamentos/estoque-baixo?limite=10	Lista medicamentos com estoque abaixo do limite (padrão: 10)	200 OK
6. Exemplos de JSON
Cadastro e atualização (POST e PUT)
json
{
  "nome": "Dipirona 500mg",
  "descricao": "Analgésico e antitérmico",
  "preco": 8.50,
  "quantidadeEstoque": 40,
  "dataValidade": "2027-08-30"
}
Resposta do POST (201)
json
{
  "id": 1,
  "nome": "Dipirona 500mg",
  "descricao": "Analgésico e antitérmico",
  "preco": 8.50,
  "quantidadeEstoque": 40,
  "dataValidade": "2027-08-30"
}
Outros exemplos para cadastro
json
{
  "nome": "Paracetamol 750mg",
  "descricao": "Analgésico para dor e febre",
  "preco": 12.90,
  "quantidadeEstoque": 25,
  "dataValidade": "2027-05-15"
}
json
{
  "nome": "Amoxicilina 500mg",
  "descricao": "Antibiótico",
  "preco": 29.90,
  "quantidadeEstoque": 8,
  "dataValidade": "2027-01-10"
}
7. Como testar
No Postman, envie os POST acima com Body > raw > JSON e confirme o 201.
Consulte a listagem com GET /medicamentos.
Teste um ID inexistente (por exemplo, GET /medicamentos/999) e confirme o 404.
No pgAdmin, conectado ao banco farmacia, confira os dados:
sql
SELECT * FROM medicamentos;
Reinicie a aplicação e verifique se os registros foram preservados.
8. Status das funcionalidades
[x] RF01 — Cadastrar
[x] RF02 — Listar
[x] RF03 — Consultar por ID
[x] RF04 — Atualizar
[x] RF05 — Excluir
[x] RF06 (opcional) — Busca por nome e estoque baixo

Pendências: nenhuma até o momento. Próximo passo: construir a interface em React consumindo esta API.
