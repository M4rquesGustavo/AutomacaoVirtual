#lenguage: pt


  Feature: Compra e criação de conta do usuario

  Background:
  Given que estou na pagina inicial

  Scenario: Comprar e Criar conta
    When quando pesquisar
    And comprar um produto
    And vou criar uma conta no site
    | date of birth | 10 5 1998 |
    | street type   | 1         |
    | state         | 1         |
    Then poderiei comprar meu produto