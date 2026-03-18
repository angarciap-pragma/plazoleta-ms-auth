# AGENTS.md

## Proposito
Este repositorio implementa autenticacion y emision de JWT para el reto plazoleta.

## Responsabilidades
- login
- validacion de credenciales
- generacion de JWT
- entrega del token al cliente

## Reglas obligatorias
- Explicar en espanol cada paso antes de ejecutarlo.
- Preguntar al usuario antes de modificar codigo o seguir al siguiente paso.
- No avanzar hasta que el usuario pruebe.
- Todo el codigo, endpoints y logs en ingles.
- JavaDoc de clases en espanol.
- README y documentacion interna en espanol.
- OpenAPI obligatorio.
- Entregar cURL de cada endpoint implementado.
- Mantener el proyecto limpio de hallazgos de SonarLint antes de cerrar cada paso.
- Mientras no exista SonarQube o SonarCloud configurado, validar calidad con criterio equivalente a SonarLint mediante build, test, cobertura y revisión estática local.

## Reglas de arquitectura
- Arquitectura hexagonal.
- DTO solo en infraestructura.
- Application sin Spring.
- Un UseCase por operacion.
- Un Port por agregado.
- Dominio rico.
- Validaciones de formato en DTO y negocio en dominio.
- MapStruct para mapeo.
- Lombok para reducir boilerplate.

## Reglas de seguridad
- Este microservicio es el unico que genera JWT.
- Debe consumir `plazoleta-common-lib` desde `mavenLocal()`.
- No duplicar `ErrorResponse`, `GlobalExceptionHandler`, utilidades JWT ni constantes ya existentes en `plazoleta-common-lib`.
- La estructura de claims debe ser homogenea con los demas microservicios.
- Los claims base esperados son `userId`, `role` y `email`, salvo que el usuario apruebe otra cosa.
- No inventar estrategias distintas de seguridad sin aprobacion del usuario.
- Secretos, issuer y expiracion del token deben quedar parametrizados, nunca quemados en codigo.

## Reglas de configuracion
- Toda configuracion debe definirse en `application.properties` y `@ConfigurationProperties`.
- No dejar credenciales, secretos o tiempos de expiracion hardcodeados.

## Reglas de contrato HTTP
- Endpoint esperado:
  - `POST /auth/login`
- La respuesta HTTP debe ser directa, sin wrapper `success/data`.
- Los errores deben usar el formato estandar compartido desde `plazoleta-common-lib`.
- El contrato del endpoint debe quedar documentado en OpenAPI con ejemplos de request, response y errores.

## Reglas de pruebas
- Cada cambio debe incluir pruebas unitarias.
- Antes de cerrar un paso ejecutar:
  - `./gradlew clean build`
  - `./gradlew test`
  - `./gradlew jacocoTestReport`
- Entregar la ruta del reporte HTML de JaCoCo.
- No cerrar un paso si la cobertura cae frente al ultimo estado validado sin aprobacion del usuario.

## Forma de trabajo
1. proponer el componente o paso a crear
2. esperar aprobacion
3. implementar
4. indicar como probar con `bootRun`
5. entregar cURL del login o del endpoint implementado
6. explicar como validar el token emitido
7. esperar validacion del usuario antes de continuar

## Al terminar un cambio
- listar archivos modificados
- indicar como probar con `bootRun`
- entregar cURL del login
- entregar comandos de build, test y jacoco
- indicar como validar el token emitido
- esperar validacion del usuario
