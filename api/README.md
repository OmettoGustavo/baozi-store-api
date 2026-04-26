\# Baozi Store API 🥟



Projeto prático desenvolvido para a disciplina de Desenvolvimento Web Back End.



\## 🛠️ Tecnologias Utilizadas

\- Java 21 / Spring Boot 3

\- Spring Data JPA / Hibernate

\- MySQL

\- Maven



\## ⚙️ Como Executar o Projeto

Para garantir a segurança dos dados, as credenciais do banco de dados não estão expostas no código. Antes de rodar a aplicação, configure as seguintes \*\*Variáveis de Ambiente\*\* no seu sistema ou IDE:



\- `DB\_USERNAME`: O seu usuário do MySQL (ex: root)

\- `DB\_PASSWORD`: A sua senha do MySQL



O projeto está configurado para se conectar ao banco de dados chamado `loja\_baozi` na porta padrão `3306`.



\## 🚀 Endpoints Principais

\- `POST /clientes`: Cadastro de novos clientes.

\- `GET /clientes`: Listagem geral.

\- `POST /produtos`: Cadastro de itens no catálogo.

\- `POST /pedidos`: Registro de novas vendas.

