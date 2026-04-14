Feature: Pruebas del servicio login de Demoblaze

  Background:
    * url baseUrl
    * header Content-Type = 'application/json'

  Scenario: Usuario y password correcto en login
    * def username = 'login_' + java.util.UUID.randomUUID()
    * def password = 'Test1234'
    * def signupBody =
    """
    {
      "username": "#(username)",
      "password": "#(password)"
    }
    """

    Given path 'signup'
    And request signupBody
    When method post
    Then status 200

    Given path 'login'
    And request signupBody
    When method post
    Then status 200
    * print 'ENTRADA LOGIN CORRECTO:', signupBody
    * print 'SALIDA LOGIN CORRECTO:', response

  Scenario: Usuario y password incorrecto en login
    * def requestBody =
    """
    {
      "username": "usuario_incorrecto_demo",
      "password": "PasswordIncorrecto"
    }
    """

    Given path 'login'
    And request requestBody
    When method post
    Then status 200
    * print 'ENTRADA LOGIN INCORRECTO:', requestBody
    * print 'SALIDA LOGIN INCORRECTO:', response