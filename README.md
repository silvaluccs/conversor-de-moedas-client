# Conversor de Moedas com HTTPClient

Este projeto é um conversor de moedas baseado em Java que utiliza a API ExchangeRate-API para realizar conversões entre diferentes moedas. Ele é executado diretamente no terminal, onde o usuário fornece uma chave de API válida e seleciona os pares de moedas para conversão.

## Arquivos do Projeto

### `App.java`
Este é o arquivo principal do projeto. Ele:
- Lê a chave da API a partir dos argumentos do programa.
- Solicita que o usuário insira um par de moedas para conversão e o valor a ser convertido.
- Faz requisições HTTP para a API para recuperar as taxas de câmbio.
- Exibe o valor convertido ao usuário.

### `Currencies.java`
Este arquivo define um enumerador (`enum`) com as moedas suportadas pelo sistema, como USD, BRL, EUR, etc.

### `ConversionResponse.java`
Este arquivo utiliza a biblioteca Jackson para mapear a resposta JSON da API em um objeto Java. Ele contém campos para a taxa de conversão (`conversion_rate`) e o resultado da conversão (`result`).

## Configuração

1. Certifique-se de ter o Java 11 (ou superior) instalado.
2. Obtenha uma chave de API gratuita do [ExchangeRate-API](https://www.exchangerate-api.com/).
3. Clone este repositório.
4. Compile o projeto usando uma ferramenta como `maven` ou execute diretamente.

## Execução
1. Navegue até o diretório onde o código está localizado.
2. Compile o projeto:
   ```bash
   javac -d . src/main/java/br/com/lucas/*.java
   ```
3. Execute o programa fornecendo sua chave de API como argumento:
   ```bash
   java br.com.lucas.App SUA_API_KEY
   ```
4. Selecione o par de moedas conforme as opções apresentadas no terminal.
5. Insira o valor a ser convertido.
6. Veja o valor convertido exibido no terminal.

## Exemplo
### Entrada:
```
java br.com.lucas.App SUA_API_KEY
Choose the pair source and target currencies:
1. USD -> BRL | 2. BRL -> USD | 3. EUR -> BRL
4. BRL -> EUR | 5. GBP -> BRL | 6. BRL -> GBP
7. ARS -> BRL | 8. BRL -> ARS | 9. CAD -> BRL
10. BRL -> CAD | 11. AUD -> BRL | 12. BRL -> AUD
1
Enter the amount to be converted:
100
```

### Saída:
```
Converted amount: 481.52 BRL
```

## Dependências
O projeto utiliza as seguintes dependências:
- `HttpClient` para realizar as requisições HTTP.
- `Jackson ObjectMapper` para processar o JSON da API.

## Observações
- Certifique-se de utilizar uma chave de API válida e verificar a quota disponível.
- O código trata exceções que podem ocorrer durante as requisições à API, mas pode ser melhorado para lidar com erros específicos de conexão ou resposta.

## Melhorias Futuras
- Adicionar suporte a mais moedas.
- Permitir entrada e saída em outros idiomas.
- Criar uma interface gráfica para maior usabilidade.

