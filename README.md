<h1 align="center">Expressions Calculator</h1>

Expressions Calculator é um software desenvolvido em java
Sua função é ler uma expressão matemática passada pela linha de comando e interpretá-la para produzir o seu resultado
seguindo a precedência de cada operador

## Operações Suportadas
- Adição: '+'
- Subtração '-'
- Multiplicação: '*'
- Divisão: '/'
- Módulo: '%'
- Potenciação: '^'

## Tecnologias

- Java 21
- Maven

## Pré-requisitos
- [JDK 21](https://adoptium.net/) ou superior
- [Maven](https://maven.apache.org/) 3.8+

## Como Executar
```bash
# 1. Clone o repositório:
git clone https://github.com/Eri-ux209/expressions-calculator

# 2. Entre na pasta do projeto:
cd expressions-calculator

# 3. Compile o projeto:
mvn clean compile

# 4. Execute:
mvn exec:java
```
## Exemplos

 
| Expressão      |Resultado  |
|------------------|-----------|
| `3 + 4 * 2`      | `11`      |
| `10 / 2 - 3`     | `2`       |
| `17 % 5 + 1`     | `3`       |
| `(1+2)*5`        | `15`      |
| `((2*2)+(3^2))-3`| `10`      |


## Próximos Passos

- [x] Suporte a parênteses
- [x] Números decimais
- [x] Potenciação

## Licença
Distribuído sob a licença MIT. Veja `LICENSE` para mais informações.