# Projeto integrador — Programação para Internet II
IFPI Campus Corrente | ADS | Professor Misael Costa Júnior

## 1. Preparação
Java 21, Maven, IntelliJ, PostgreSQL, pgAdmin e Postman.
No pgAdmin, crie o banco `projeto_integrador` (Databases > Create > Database), ou execute `CREATE DATABASE projeto_integrador;` conectado a outro banco.
Abra a pasta que contém o pom.xml no IntelliJ. Em src/main/resources/application.properties, substitua SUA_SENHA pela senha local do PostgreSQL (ou configure DB_PASSWORD no ambiente). Ajuste usuário e porta se necessário. Não publique credenciais reais no GitHub.

## 2. Execução
Na raiz do projeto:
```bash
mvn clean compile
mvn spring-boot:run
```
Ou execute ApiProjetoApplication pelo IntelliJ. Aguarde a inicialização na porta 8080.

## 3. Teste inicial
POST http://localhost:8080/itens — Body > raw > JSON:
```json
{"nome":"Exemplo","descricao":"Primeiro registro"}
```
Esperado: HTTP 201 e objeto com ID gerado.
GET http://localhost:8080/itens — esperado: HTTP 200 e lista JSON.
No Query Tool do banco projeto_integrador: `SELECT * FROM itens;`

## 4. Atividade em duplas
- Escolha um tema (biblioteca, estoque, filmes, tarefas, jogos ou outro).
- Adapte Item e seus atributos ao tema; ajuste getters/setters, nomes das classes, imports e endpoint se renomear a entidade.
- Teste cadastro e listagem antes de avançar. Esse é o resultado mínimo.
- Implemente consulta por ID (findById), atualização (findById e save) e exclusão (existsById e deleteById). Retorne 404 para IDs inexistentes; 204 para exclusão bem-sucedida.
- Desafio extra: busca ou filtro relacionado ao tema.
- Cadastre três registros, confira no pgAdmin e reinicie a API para verificar persistência.
- Preserve o projeto para a próxima aula: construiremos o frontend React separadamente.

## 5. Problemas comuns
Connection refused: confira o serviço e porta do PostgreSQL.
Password authentication failed: confira usuário e senha.
Database does not exist: crie o banco indicado.
Port 8080 already in use: encerre a outra aplicação ou ajuste a porta e URLs.
