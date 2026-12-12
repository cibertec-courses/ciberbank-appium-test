Feature: Transferencias en Ciberbank
  Como cliente de CiberBank
  Quiero transferir dinero a mis beneficiarios
  Para pagar sin ir a una agencia


  Scenario Outline: Monto no permitido
    Given que Jaime abre la app CiberBank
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
