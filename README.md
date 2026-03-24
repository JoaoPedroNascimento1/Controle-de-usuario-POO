# 📌 Sistema de Controle de Usuários (POO em Java)

## 📖 Descrição

Este projeto consiste em um sistema de controle de usuários desenvolvido em **Java puro**, com foco na aplicação de conceitos fundamentais de **Programação Orientada a Objetos (POO)**.

O sistema permite gerenciar usuários em memória, realizando operações como cadastro, consulta, atualização e remoção, simulando um cenário real de gerenciamento de dados sem dependência de frameworks externos.

O principal objetivo do projeto é demonstrar domínio de conceitos essenciais como encapsulamento, organização de código, manipulação de coleções e aplicação de regras de negócio.

---

## 🚀 Tecnologias Utilizadas

* **Java**
* **Programação Orientada a Objetos (POO)**
* **Collections Framework (List, ArrayList)**
* **Scanner (entrada de dados via console)**

Ferramentas:

* Git e GitHub
* IDE (IntelliJ / Eclipse)

---

## 🏗️ Arquitetura e Decisões Técnicas

O projeto segue uma estrutura simples baseada em separação de responsabilidades:

```id="3ezzum"
Main → Service → Model (Usuario)
```

### 🔹 Decisões adotadas:

* Separação da lógica de negócio em uma camada de serviço
* Encapsulamento dos atributos da entidade `Usuario`
* Utilização de `ArrayList` para armazenamento em memória
* Implementação de controle de IDs para identificação dos usuários

Essa organização facilita a manutenção do código e prepara o projeto para futuras evoluções.

---

## ⚙️ Funcionalidades

* ✅ Cadastrar usuário
* ✅ Listar usuários
* ✅ Listar usuário por ID
* ✅ Atualizar usuário
* ✅ Remover usuário

---

## ▶️ Como Executar o Projeto

### 📋 Pré-requisitos

* Java JDK instalado (versão 8 ou superior)

---

### ⚙️ Passo a passo

```bash id="e7ehcp"
# Clonar o repositório
git clone https://github.com/JoaoPedroNascimento1/Controle-de-usuario-POO.git

# Entrar na pasta
cd Controle-de-usuario-POO

# Compilar
javac Main.java

# Executar
java Main
```

---

### 🖥️ Execução

O sistema é executado via terminal, permitindo interação por meio de um menu com opções como:

* Cadastrar usuário
* Listar usuários
* Buscar usuário por ID
* Atualizar usuário
* Remover usuário

---

## 📡 Estrutura de Execução (Fluxo)

1. O usuário inicia o sistema
2. Seleciona uma opção no menu
3. O sistema processa a ação
4. A lista de usuários é atualizada em memória

---

## 📂 Estrutura de Pastas

```id="rtn9cc"
src/

├── Main.java              # Classe principal (entrada do sistema)
├── Usuario.java          # Modelo de usuário (entidade)
├── UsuarioService.java   # Regras de negócio
```

---

## 👨‍💻 Autor

**João Pedro Nascimento**

* GitHub: [https://github.com/JoaoPedroNascimento1](https://github.com/JoaoPedroNascimento1)
* LinkedIn: *(https://www.linkedin.com/in/joaopedronascimento1/)*

---
