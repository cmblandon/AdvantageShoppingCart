Feature: crear usuario
  Description: Crear usuario en el sitio AdvantageDemo

  Background: Ingreso al sitio AdvantageDemo
    Given El usuario ingresa al sitio http://advantageonlineshopping.com/

  Scenario: crear usuario
    Given El usuario ingresa a la opcion registro
    When Ingresa todos los campos del formulario
      | username | email             | password | confirmPassword | first_name | last_name |
      | cblandon | cristian@test.com | Qwer1234 | Qwer1234        | Cristian   | Blandon   |
    And Presiona el boton REGISTER
    Then Se crea el nuevo usuario