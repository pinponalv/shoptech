package com.companny.pinponalv.shoptech.exception;

import com.auth0.jwt.exceptions.JWTVerificationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

/**Nota para entender mejor esta parte
 * Basicamente este es el punto central donde las excepciones se convertiran en respuestas http
 *
 * Funciona asi: en un controller llamo a un service, si en ese service lanza una excepcion
 * esta sube hasta el controller que no lo atrapa, asi que spring busca un metodo con una anotacion
 * @ExceptionHandler para devolver esa respuesta al cliente
 *
 *
 * Con esto nos ahorramos en tener la necesidad de usar try/catch para armar respuestas de error.
 * Si varios metodos sirven para una excepcion, spring eligira el mas especifico
 * **/

/* ProblemDetail: formato estandar de Spring para errores. Ejemplo:
 * {"title":"Not Found","status":404,"detail":"Product not found","instance":"/products/9"}
 *
 * Se hereda de ResponseEntityExceptionHandler para que los errores propios de Spring MVC
 * (JSON mal formado, metodo no permitido, etc) conserven su codigo y no terminen en 500.
 *
 * Importante: los errores que ocurren en los filtros de Spring Security (antes de llegar
 * al controller) no pasan por esta clase.
 *
 * @Slf4j: Lombok crea la variable log para escribir en la consola.*/
@Slf4j
@RestControllerAdvice //Aplica toda esta clase a todos los controllers y devuelve el resultado como json
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    //404: lo que se pidio no existe
    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleNotFound(ResourceNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    //409: choca con datos existentes o con una regla de negocio
    @ExceptionHandler(ConflictException.class)
    public ProblemDetail handleConflict(ConflictException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    /*409: la base de datos rechazo la operacion (unique, nullable, llave foranea).
     * Es el respaldo para lo que no se valido antes en el service.
     * El detalle real solo va al log porque puede mostrar nombres de tablas y columnas*/
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrity(DataIntegrityViolationException e) {
        log.warn("Violacion de integridad de datos", e);
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "La operacion entra en conflicto con datos existentes");
    }

    /*401: no se pudo comprobar quien es el usuario (credenciales o token invalidos).
     * Un mismo metodo puede atrapar varias excepciones.
     * El mensaje es generico para no revelar si el email existe*/
    @ExceptionHandler({AuthenticationException.class, JWTVerificationException.class})
    public ProblemDetail handleAuthentication(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Credenciales invalidas");
    }

    /*403: se sabe quien es el usuario pero no tiene permiso.
     * Hay que declararlo porque si no, lo atraparia handleUnexpected y saldria como 500*/
    @ExceptionHandler(AccessDeniedException.class)
    public ProblemDetail handleAccessDenied(AccessDeniedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, "No tienes permiso para realizar esta accion");
    }

    /*500: cualquier excepcion que no tenga un metodo propio.
     * El error completo queda en el log y al cliente solo se le da un mensaje generico*/
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception e) {
        log.error("Error no controlado", e);
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrio un error inesperado");
    }

    /*400: fallo una validacion de @Valid (@NotBlank, @NotNull, etc).
     * Se usa @Override porque la clase padre ya maneja esta excepcion; aqui solo se
     * cambia la respuesta para agregar el mensaje de cada campo en "errors"*/
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException e, HttpHeaders headers,
                                                                  HttpStatusCode status, WebRequest request) {
        //LinkedHashMap conserva el orden en que se agregan los campos
        Map<String, String> errors = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, "Datos invalidos");
        //setProperty agrega un campo extra al JSON de la respuesta
        problem.setProperty("errors", errors);
        return handleExceptionInternal(e, problem, headers, status, request);
    }
}
