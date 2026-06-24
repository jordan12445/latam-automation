Feature: Busqueda de vuelos LATAM

  Scenario: Busqueda exitosa de vuelo solo ida
    Given que el usuario ingresa a LATAM
    When selecciona vuelo solo ida
    And ingresa Bogota como origen
    And ingresa Medellin como destino
    And selecciona una fecha futura
    And hace clic en buscar
    Then debe visualizar vuelos disponibles

  Scenario: Busqueda exitosa de vuelo ida y regreso
    Given que el usuario ingresa a LATAM
    When selecciona ida y vuelta
    And ingresa Bogota como origen
    And ingresa Cali como destino
    And selecciona fecha de ida
    And selecciona fecha de regreso
    And hace clic en buscar
    Then debe visualizar vuelos de ida y regreso

  Scenario: Validacion origen y destino iguales
    Given que el usuario ingresa a LATAM
    When ingresa Bogota como origen
    And ingresa Bogota como destino
    And selecciona una fecha valida
    And hace clic en buscar
    Then debe visualizar mensaje de validacion