# ViaCEP Loading - Java

Projeto desenvolvido para a disciplina **Desenvolvimento de Sistemas Distribuídos**, utilizando **Java**, **Maven** e **VSCode**.

## Objetivo

Criar uma aplicação em Java que consome a **API ViaCEP** para buscar informações de um CEP informado pelo usuário.

Enquanto a aplicação realiza a requisição para a API, uma **animação de carregamento (loading)** é exibida no terminal até que a resposta seja recebida.

A busca do CEP é executada utilizando **Thread**, permitindo que a animação continue rodando enquanto a requisição é realizada.

## Tecnologias utilizadas

- Java (JDK 21 ou superior)
- Maven
- VSCode
- Biblioteca **Gson** (para conversão de JSON para objeto Java)
- API pública **ViaCEP**

API utilizada:

https://viacep.com.br/ws/{CEP}/json/
