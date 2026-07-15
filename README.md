# Gerenciador de Compras em Java 🛒

Este é um projeto simples de console desenvolvido em Java que simula o controle de limite de um cartão de crédito. Ele permite que o usuário registre compras informando uma descrição e um valor, validando se há limite disponível antes de aprovar cada transação.

## Funcionalidades

* **Validação de Limite:** O sistema impede compras que excedam o limite disponível no momento.
* **Histórico de Compras:** Armazena todas as compras realizadas com sucesso durante a execução.
* **Ordenação por Valor:** Ao encerrar o programa, a lista de compras é exibida ordenada do menor para o maior preço (utilizando a interface `Comparable`).

## Tecnologias Utilizadas

* **Java** (Versão 17 ou superior recomendada)
* **Scanner** (Para leitura de dados no console)
* **Collections** (Para gerenciamento e ordenação da lista de compras)

## Como Executar o Projeto

1. Certifique-se de ter o JDK instalado em sua máquina.
2. Compile e execute a classe principal:
   ```bash
   javac PrincipalCompras.java Compras.java
   java PrincipalCompras