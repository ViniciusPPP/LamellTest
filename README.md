# LamellTest – Projeto de Testes

Este projeto contém os testes unitários do sistema Lamell.

O objetivo é validar uma regra de negócio simples, sem acesso a banco de dados, conforme solicitado na Etapa 7 do Projeto Integrador.

## Projeto testado

Projeto principal: **Lamell**

Classe testada:
- CalculadoraService

Método testado:
- calcularTotalVenda(double preco, int quantidade)

## Descrição do teste

Foi criado um teste unitário para verificar se o cálculo do valor total de uma venda está correto, multiplicando o preço pela quantidade.

O teste valida se o resultado retornado pelo método corresponde ao valor esperado.

## Estrutura do projeto

- Projeto de testes separado do projeto principal
- Testes localizados em:
  Test Packages → Service

Arquivo de teste:
- CalculadoraServiceTest.java


