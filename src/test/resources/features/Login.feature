Feature: Pruebas integrales de Login AcmeBank

  Scenario: Login exitoso
    Given que ingreso a la pagina de AcmeBank
    When ingreso el usuario "admin"
    And ingreso la contraseña "12345"
    And hago clic en Login
    Then deberia aparecer el mensaje "Bienvenido, admin"

  Scenario: Credenciales invalidas
    Given que ingreso a la pagina de AcmeBank
    When ingreso el usuario "incorrecto"
    And ingreso la contraseña "incorrecta"
    And hago clic en Login
    Then deberia aparecer el mensaje "Credenciales inválidas"