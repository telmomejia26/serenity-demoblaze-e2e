Feature: Pruebas del servicio signup de Demoblaze

  Background:
    * url baseUrl
    * header Content-Type = 'application/json'

  Scenario: Crear un nuevo usuario en signup
    * def username = 'telmo_' + java.util.UUID.randomUUID()
    * def password = 'Test1234'
    * def requestBody =
    """
    {
      "username": "#(username)",
      "password": "#(password)"
    }
    """

    Given path 'signup'
    And request requestBody
    When method post
    Then status 200
    * print 'ENTRADA SIGNUP NUEVO USUARIO:', requestBody
    * print 'SALIDA SIGNUP NUEVO USUARIO:', response

  Scenario: Intentar crear un usuario ya existente
    * def existingUser = 'usuario_existente_' + java.util.UUID.randomUUID()
    * def existingPassword = 'Test1234'
    * def requestBody =
    """
    {
      "username": "#(existingUser)",
      "password": "#(existingPassword)"
    }
    """

    Given path 'signup'
    And request requestBody
    When method post
    Then status 200

    Given path 'signup'
    And request requestBody
    When method post
    Then status 200
    * print 'ENTRADA SIGNUP USUARIO EXISTENTE:', requestBody
    * print 'SALIDA SIGNUP USUARIO EXISTENTE:', response