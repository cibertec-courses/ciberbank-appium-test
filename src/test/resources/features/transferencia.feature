Feature: Transferencias en Ciberbank
  Como cliente de CiberBank
  Quiero transferir dinero a mis beneficiarios
  Para pagar sin ir a una agencia

  Background:
    Given que Jaime abre la app CiberBank

  Scenario Outline: Monto no permitido
    And inicia sesion con usuario "<usuario>" y contrasenia "Cibertec123"
    When intenta transferir un monto de "<monto>"
    Then deberia ver el mensaje de transferencia "<mensaje>"
    @CP-09
    Examples: Monto en cero
      | usuario | monto | mensaje                        |
      | jaime   | 0     | El monto debe ser mayor a cero |
    @CP-10
    Examples: Monto mayor al saldo
      | usuario  | monto | mensaje            |
      | sinsaldo | 100   | Saldo insuficiente |
    @CP-11
    Examples: Monto mayor al limite
      | usuario | monto | mensaje                                       |
      | jaime   | 3500  | Excede el límite de S/ 3,000.00 por operación |

  @CP-12
  Scenario: Programa la Transferencia
    And inicia sesion con usuario "jaime" y contrasenia "Cibertec123"
    When programa la transferencia para otra fecha
    Then deberia ver la fecha de hoy

  @CP-14
  Scenario: Cambiar la cuenta origen
    And inicia sesion con usuario "jaime" y contrasenia "Cibertec123"
    When elije la cuenta de origen "Cuenta Corriente Soles - 191-9876543-0-22"
    Then deberia ver el saldo "Saldo disponible: S/ 12,300.50"

  @CP-35 @e2e
  Scenario: Transferir y revisar el movimiento
    When inicia sesion con usuario "jaime" y contrasenia "Cibertec123"
    And transfiere un monto de "250.50"
    Then deberia ver la constancia "Operación exitosa"
    When vuelve al inicio
    Then su saldo principal deberia ser de "S/ 4,599.50"
    When revisa sus movimientos
    Then el ultimo movimiento deberia ser de "- S/ 250.50"
