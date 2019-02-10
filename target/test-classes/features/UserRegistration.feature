Feature: crear usuario
  Description: Crear usuario en el sitio AdvantageDemo

  Background: Ingreso al sitio AdvantageDemo
    Given El usuario ingresa al sitio http://advantageonlineshopping.com/

  Scenario: crear usuario
    Given El usuario ingresa a la opcion registro
    When Ingresa todos los campos del formulario
      | password | confirmPassword | first_name | last_name | phone_number | country  | city     | address | region    | postal_code |
      | Qwer1234 | Qwer1234        | Cristian   | Blandon   | 30012345     | colombia | medellin | bello   | antioquia | 050022      |

    And Presiona el boton REGISTER
    Then Se crea el nuevo usuario