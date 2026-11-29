# Baozi Store

Extraia o ZIP. Na pasta do pom.xml, com JDK 17 ou 21 e Maven 3.9 instalados, execute `mvn clean test` e depois `mvn spring-boot:run`. O primeiro uso baixa as dependências do Maven Central. A API responde em http://localhost:8080/api/clientes. Encerre com Ctrl+C. O H2 mantém os dados na pasta dados. A suíte usa outro banco em memória.

## Demonstração no Postman

Importe postman/Baozi.postman_collection.json. Nas variáveis da coleção, substitua [NOME+RU] em nomeRU pelo seu nome seguido do RU. Envie as 12 requisições na ordem apresentada. Os scripts guardam os IDs retornados. A listagem é um array e o DELETE retorna 204 com corpo vazio. Capture método, URL, status, corpo de entrada e resposta conforme aplicável. Exclua o pedido antes do produto e do cliente. O relatório especifica campos e regras.
