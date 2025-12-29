# Sistema Bancário em Java

## Descrição
Este projeto em Java simula operações básicas de uma conta bancária no terminal.  
O usuário pode criar uma conta, fazer depósito, realizar saque e ver o saldo atualizado.

## Estrutura do Projeto
O código está organizado em dois pacotes:

- `application`
    - `Main.java` – classe principal que executa o programa
- `entities`
    - `Bank.java` – classe que representa a conta bancária

## Como Executar
1. Abra o projeto no IntelliJ IDEA.
2. Localize o arquivo `Main.java` em `src/application`.
3. Execute o método `main`.
4. Insira os dados quando solicitado no terminal.

## O que o Programa Faz
1. Pergunta o número da conta.
2. Pergunta o nome do titular.
3. Pergunta se haverá depósito inicial.
    - Se sim, pede o valor inicial.
4. Exibe os dados da conta.
5. Pede um valor de depósito e atualiza o saldo.
6. Pede um valor de saque, aplica uma taxa fixa (R$5) e atualiza o saldo.
7. Mostra novamente os dados da conta após cada operação.

## Exemplo de Entrada/Saída

Enter account number: 8532
Enter account holder: Maria Brown
Is there an initial deposit (y/n)? y
Enter initial deposit value: 500.00

Account 8532, Holder: Maria Brown, Balance: $ 500.00

Enter a deposit value: 200.00
Updated account data:
Account 8532, Holder: Maria Brown, Balance: $ 700.00

Enter a withdraw value: 100.00
Updated account data:
Account 8532, Holder: Maria Brown, Balance: $ 595.00

Código

## Classe `Bank` – Descrição Rápida
- **Atributos:**
    - `holderName`: nome do titular
    - `numberAccount`: número da conta
    - `depositValue`: saldo
    - `SAQUE_TAXA`: taxa fixa para saque
- **Construtores:**
    - Com depósito inicial
    - Sem depósito inicial
- **Métodos:**
    - `deposit(double amount)` – adiciona ao saldo
    - `withdraw(double amount)` – subtrai do saldo + taxa
    - `toString()` – formata a saída dos dados da conta

## Objetivos de Aprendizado
- Classes e objetos
- Construtores
- Encapsulamento
- Entrada de dados no console