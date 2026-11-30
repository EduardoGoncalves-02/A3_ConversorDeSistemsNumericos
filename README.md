# 🔢 Conversor de Sistemas Numéricos

Aplicação desktop desenvolvida em Java, utilizando JavaFX para a interface gráfica e Maven para o gerenciamento do projeto. O sistema permite realizar conversões entre diferentes sistemas numéricos de maneira prática e intuitiva.

## 📌 Sobre o Projeto

O Conversor de Sistemas Numéricos permite realizar conversões entre quatro bases numéricas:

- **Decimal (Base 10)**
- **Binário (Base 2)**
- **Octal (Base 8)**
- **Hexadecimal (Base 16)**

O aplicativo conta com duas telas, oferecendo tanto ferramentas práticas de conversão quanto conteúdos explicativos para auxiliar na compreensão dos sistemas numéricos.

## 🚀 Funcionalidades

### 1. Tela principal — Conversor

A tela principal reúne as ferramentas para realizar conversões de maneira prática e automática.

- Conversão automática entre as quatro bases numéricas.
- Atualização dos demais campos conforme o usuário digita um valor.
- Histórico das conversões realizadas.
- Possibilidade de selecionar e reutilizar conversões anteriores.
- Opção para limpar o histórico.
- Botões para copiar os resultados para a área de transferência.
- Botão para restabelecer os campos de conversão.

### 2. Segunda tela — Tabela de conversão e explicações

A segunda tela foi desenvolvida para complementar a experiência do usuário, apresentando informações que ajudam a compreender melhor o funcionamento dos sistemas numéricos.

- Tabela de conversão entre os sistemas decimal, binário, octal e hexadecimal.
- Informações rápidas sobre cada sistema de numeração.
- Pequenas explicações sobre como funcionam as conversões entre as bases.
- Conteúdo de apoio para facilitar a consulta e o aprendizado.

## 🛠️ Tecnologias utilizadas

- **Java:** linguagem utilizada no desenvolvimento da aplicação.
- **JavaFX:** criação da interface gráfica.
- **FXML:** estruturação dos componentes das telas.
- **Maven:** gerenciamento de dependências e execução do projeto.
- **CSS:** estilização e personalização visual da interface.

## 📂 Estrutura do Projeto

```text
conversor/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/unisul/conversor/
│       │       ├── App.java
│       │       ├── PrimaryController.java
│       │       ├── ConversorService.java
│       │       └── ...
│       └── resources/
│           └── com/unisul/conversor/
│               ├── primary.fxml
│               ├── secondary.fxml
├── pom.xml
└── README.md
```

## ▶️ Como executar o projeto

### Pré-requisitos

- JDK instalado e configurado.
- Apache Maven.
- IDE compatível com projetos Java, como IntelliJ IDEA, Eclipse ou NetBeans.
- Executando pela IDE
1. Faça o download ou clone deste repositório.
2. Abra o projeto na IDE.
3. Aguarde o Maven carregar as dependências.
4. Localize a classe App.java.
5. Execute a aplicação.

📚 Conceitos aplicados

Durante o desenvolvimento, foram trabalhados conceitos importantes da programação e do desenvolvimento de aplicações:

-Sistemas de numeração e conversão entre bases.

-Programação orientada a objetos.

-Separação entre interface gráfica e lógica da aplicação.

-Manipulação de eventos.

-Utilização de componentes JavaFX.

-Organização de interfaces com FXML.

-Gerenciamento de dependências com Maven.

-Manipulação de listas e histórico de dados.

🎓 Objetivo acadêmico

Este projeto tem como objetivo aplicar, na prática, os conhecimentos adquiridos durante o curso de ADS e Ciência da Computação, unindo conceitos matemáticos relacionados aos sistemas de numeração ao desenvolvimento de uma aplicação desktop com interface gráfica.

A inclusão de uma segunda tela com tabela e explicações também busca tornar o aplicativo um recurso de consulta e aprendizado, além de uma ferramenta de conversão.

👥 Autoria

Projeto acadêmico desenvolvido por estudantes do curso de ADS e Ciência da Computação da Unisul.
Julia Dick, Eduardo Daniel Gonçalves Pereira e Gustavo Leão.


---

**Conversor de Sistemas Numéricos** — uma aplicação desenvolvida para facilitar a conversão e o estudo de diferentes bases numéricas.
