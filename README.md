# Sistema de Biblioteca - Projeto de Testes

Este projeto implementa um sistema de gerenciamento de biblioteca utilizando a arquitetura MVC (Model-View-Controller) e aplicando a metodologia TDD (Test-Driven Development) para garantir a qualidade e a ausência de bugs no código.

## Como Executar os Testes

Para rodar a suíte completa de testes unitários, funcionais e de integração, utilize a sua IDE (IntelliJ/Eclipse) ou execute através do terminal na raiz do projeto:

Com Maven:
`mvn test`

Com Gradle (se aplicável):
`./gradlew test`

## Organização dos Testes

O projeto segue as convenções do Java e do padrão MVC, separando as responsabilidades e seus respectivos testes:

* **Testes Unitários:** Localizados em `src/test/java/br/com/senai/biblioteca/.../[Classe]Test.java`
  * Modelos: `LivroTest.java`, `EmprestimoTest.java`
  * Serviços: `BibliotecaServiceTest.java`, `MultaCalculatorTest.java`
  * Controladores: `BibliotecaControllerTest.java`
* **Testes Funcionais:** `src/test/java/br/com/senai/biblioteca/funcional/BibliotecaFuncionalTest.java`
* **Testes de Integração:** `src/test/java/br/com/senai/biblioteca/integracao/BibliotecaIntegracaoTest.java`

## Recursos JUnit Demonstrados

Durante o desenvolvimento deste projeto, utilizamos diversos recursos avançados do framework JUnit 5 (Jupiter):

* **@Nested:** Utilizado de forma extensiva na classe `BibliotecaServiceTest` para agrupar testes logicamente relacionados (ex: `AcervoTests`, `EmprestimoTests`, `DevolucaoTests`). Isso mantém o código limpo, organizado e gera relatórios de teste muito mais fáceis de ler.
* **@ParameterizedTest:** Ideal para testar a calculadora de multas e limites de datas, passando diferentes conjuntos de valores (ex: 5, 10, 15 dias de atraso) para o mesmo método de teste, evitando a duplicação de código.
* **assertThrows:** Empregado para validar cenários de erro e regras de negócio estritas. Por exemplo, garantir que o sistema lance uma exceção apropriada ao tentar registrar um livro com parâmetros nulos ou tentar realizar devoluções inválidas.
* **@BeforeEach / @AfterEach:** O `@BeforeEach` foi utilizado em todas as classes de teste para executar o setup dos dados. Ele garante que cada teste receba instâncias limpas e "frescas" dos objetos (como instanciar a Service ou Controller do zero), garantindo o isolamento dos testes.

## Descobertas da Pesquisa

Resumo das principais descobertas sobre testes funcionais e de integração:

* **Testes Funcionais:** Validam o software contra os requisitos de negócio, operando como "Caixa Preta". O foco não é a estrutura do código, mas sim se a funcionalidade entrega o resultado esperado pelo usuário final (ex: o fluxo completo de um empréstimo).
* **Testes de Integração:** Passar em testes unitários não é suficiente se as peças não se conectam direito. O teste de integração verifica a comunicação entre diferentes módulos (ex: a Controller chamando a Service, que por sua vez atualiza a Model), pegando falhas no fluxo de dados entre as camadas do MVC.

## Referências Consultadas

* **Documentação Oficial do JUnit 5:** (https://junit.org/junit5/docs/current/user-guide/) - Utilizada como base para a sintaxe e uso das anotações `@Nested`, `@BeforeEach` e assertions avançadas.
* **Martin Fowler - Test Pyramid:** (https://martinfowler.com/articles/practical-test-pyramid.html) - Leitura para compreender a distribuição ideal e as diferenças práticas entre testes de unidade, integração e funcionais na arquitetura de um software.
* **Baeldung - Guide to JUnit 5:** (https://www.baeldung.com/junit-5) - Artigo utilizado para consultar exemplos práticos de como implementar testes de forma limpa e eficiente em Java.
