Feature: Inicio de sesion en CiberBank
  Como cliente de CiberBank
  Quiero Ingresar a la app con mi usuario y contrasenia
  Para consulta mis cuentas y hacer operaciones

  Background:
    Given que Jaime abre la app CiberBank

  @CP-02 @smoke
  Scenario: Ingreso existoso con credenciales validad
    When inicia sesion con usuario "jaime" y contrasenia "Cibertec123"
    Then deberia ver el saludo "Hola, Jaime Pretell"
    And su saldo principal deberia ser de "S/ 4,850.00"

  @CP-03
  Scenario: Contrasenia incorrecta
    When inicia sesion con usuario "jaime" y contrasenia "Clave999"
    Then deberia ver el mensaje "Credenciales inválidas"

  @CP-04
  Scenario:  Usuario bloqueado
    When inicia sesion con usuario "bloqueado" y contrasenia "Cibertec123"
    Then deberia ver el mensaje "Usuario bloqueado. Contacte a soporte"

  @CP-05
  Scenario: Campos vacios
    When inicia sesion con usuario "" y contrasenia ""
    Then deberia ver el error de usuario "EL usuario es obligatorio"
    And deberia ver el error de contrasenia "La contraseña es obligatoria"
    And deberia seguir en la pantall de inicio de sesion