# 🏦 Banco Simples — JavaFX + Persistência JSON

Aplicação Java **com interface gráfica (JavaFX)** para criar contas, **depositar**, **sacar** e **transferir** valores. Salva dados localmente em JSON (sem necessidade de banco). Inclui **regras de negócio**, **exceções** e **testes JUnit 5**.

## ✨ Funcionalidades
- Criar conta com Nome e CPF
- Listar contas com saldo
- Depósito, Saque e Transferência entre contas
- Persistência em `data/accounts.json` e `data/transactions.json`
- Troca de **pasta de dados** pela interface
- Tratamento de erros (saldo insuficiente, valores inválidos, etc.)

## 🧰 Stack
- Java 17
- JavaFX (FXML)
- Gson (JSON)
- JUnit 5
- Maven

## ▶️ Como executar
1. **Pré-requisitos**: Java 17+ e Maven instalados.
2. Clone o repositório e entre na pasta do projeto.
3. Rode:
```bash
mvn clean javafx:run
```
> Dica: Se usar IntelliJ IDEA, importe como **Maven project** e rode a classe `App`.

## 🧪 Testes
```bash
mvn -q -Dtest=com.lucasbank.BankServiceTest test
```

## 🗂️ Estrutura
```
banco-simples-javafx
├─ src/main/java
│  ├─ com/lucasbank/App.java
│  ├─ com/lucasbank/controllers/MainController.java
│  ├─ com/lucasbank/model/{Account, Transaction}.java
│  ├─ com/lucasbank/service/{BankService, BankRepository}.java
│  ├─ com/lucasbank/exception/{BusinessException, ...}.java
│  └─ module-info.java
├─ src/main/resources/com/lucasbank/view/main.fxml
├─ src/test/java/com/lucasbank/BankServiceTest.java
└─ pom.xml
```

## 🔒 Regras de negócio
- Depósitos/saques/transferências **> 0**
- **Saldo insuficiente** lança `InsufficientFundsException`
- **Conta inexistente** lança `AccountNotFoundException`

## 🗺️ Roadmap (idéias futuras)
- Autenticação e tipos de conta
- Extrato com filtro por período
- Relatórios em PDF
- Internacionalização (pt/en)
- Banco relacional (PostgreSQL) + JPA/Hibernate
- Camada REST (Spring Boot)

## 🧩 UML (simplificada)
```
+----------------+       uses        +-------------------+
|  MainController|------------------>|    BankService    |
+----------------+                   +-------------------+
        |                                    |
        | manipula                            | persiste
        v                                    v
+----------------+                   +-------------------+
|    Account     |<------------------|  BankRepository   |
+----------------+                   +-------------------+
```

---

Feito por **Lucas Oliveira Campanhin** 💙
```
Badges: Java • JavaFX • Maven • JUnit • Gson
```
