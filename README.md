# Consulta CEP Web 

Aplicação Web simples construída com **Java e Spring Boot** que consome a API pública [ViaCEP](https://viacep.com.br/) para buscar e exibir informações de endereço a partir de um CEP.

Este projeto foi desenvolvido como parte de um roteiro de estudos práticos para consolidar conceitos de desenvolvimento backend com Java, evoluindo de uma aplicação de console para uma aplicação web completa.

**Veja a versão anterior (App de Console) [aqui](https://github.com/fer-oliveiraa/SistemaConsultaCep)!**


---

## Demonstração


https://github.com/user-attachments/assets/163e2ca1-387c-4544-a696-10b8964989f5


---

## Tecnologias Utilizadas

* **Backend:**
    * [Java 21](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html)
    * [Spring Boot 3](https://spring.io/projects/spring-boot) - O framework principal para a aplicação web.
    * [Spring Web](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html) - Para criar o servidor e lidar com requisições HTTP.
    * [Maven](https://maven.apache.org/) - Gerenciador de dependências.
    * [Gson](https://github.com/google/gson) - Para "traduzir" a resposta JSON da API em objetos Java.

* **Frontend:**
    * [Thymeleaf](https://www.thymeleaf.org/) - Motor de templates para renderizar o HTML no lado do servidor.
    * HTML5
    * CSS3 (puro, direto no arquivo HTML)

* **API Externa:**
    * [ViaCEP](https://viacep.com.br/) - API pública para consulta de CEPs.

---

## Conceitos Praticados

Este projeto foi fundamental para praticar:

* **Criação de um Servidor Web:** Utilização do Spring Boot para levantar um servidor Tomcat embutido.
* **Padrão MVC (Model-View-Controller):**
    * **Controller (`CepController.java`):** Responsável por receber as requisições do navegador e orquestrar a resposta.
    * **View (`index.html`):** A camada de apresentação (HTML) renderizada pelo Thymeleaf.
    * **Model (`Endereco.java`):** A representação dos nossos dados (embora a lógica de negócio esteja no `ConsultaCep.java`).
* **Consumo de APIs Externas:** Uso do `HttpClient` nativo do Java para fazer requisições GET.
* **Deserialização de JSON:** Uso da biblioteca Gson para converter a resposta da API (JSON) em um `record` Java (`Endereco`).
* **Renderização Server-Side:** Envio de dados (o objeto `Endereco` ou uma mensagem de erro) do Controller para a View usando o `Model` do Spring.
* **Gerenciamento de Dependências:** Configuração do `pom.xml` com o Maven.

---

## Como Executar Localmente

1.  Certifique-se de ter o **Java (JDK 21 ou superior)** instalado.
2.  Clone este repositório:
    ```bash
    git clone https://github.com/fer-oliveiraa/ConsultaCepWeb.git
    ```
3.  Navegue até a pasta do projeto:
    ```bash
    cd ConsultaCepWeb
    ```
4.  Execute o projeto usando o Maven Wrapper (já incluído):
    * No Windows:
        ```bash
        ./mvnw spring-boot:run
        ```
    * No Linux/Mac:
        ```bash
        ./mvnw spring-boot:run
        ```
5.  Abra seu navegador e acesse:
    [http://localhost:8080](http://localhost:8080)

---

