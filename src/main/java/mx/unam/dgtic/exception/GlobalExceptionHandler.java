package mx.unam.dgtic.exception;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<HashMap<String, Object>> generarRespuesta(
            HttpStatusCode statusCode,
            String error,
            String mensaje,
            HttpServletRequest request,
            List<String> detalles
    ){
        HashMap<String, Object> respuesta= new HashMap<>();
        respuesta.put("timestamp", Instant.now().toString());
        respuesta.put("status", statusCode.value());
        respuesta.put("error", error);
        respuesta.put("mensaje", mensaje);
        respuesta.put("path", request.getRequestURI());
        respuesta.put("method", request.getMethod());
        respuesta.put("detalles", detalles);

        return ResponseEntity.status(statusCode).body(respuesta);
    }

    //-----------mensajes de SISTEMA-----------------
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String,Object>> manejarValidaciones(
            MethodArgumentNotValidException e,
            HttpServletRequest request
    ){
        //Lista que contiene todos los errores
        List<String> detalles=e.getBindingResult().getAllErrors()
                .stream()
                .map(error->{
                    if(error instanceof FieldError campo){
                        return campo.getField() +":"+campo.getDefaultMessage(); //si es un @Valid esperado envia valor esperado
                    }
                    return error.getDefaultMessage(); //si no es un tipo de validacion esperado envia generico
                }).toList();


        return generarRespuesta(
                HttpStatus.BAD_REQUEST, //que estatus trae
                "error de validacion", //estos son los parametros de mi metodo de generar respuesta
                "Los datos enviados no son validos",
                request,
                detalles
        );
    }

    //cuando un cuerpo JSON no está bien formado
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorCuerposMalFormados(
            HttpMessageNotReadableException e,
            HttpServletRequest request
    ){
        return generarRespuesta(
                HttpStatus.BAD_REQUEST,
                "Json no valido",
                "El json no se puede parsear, revisa tu JSON",
                request,
                null
        );
    }

    @ExceptionHandler(ResourceAlreadyExist.class)
    public ResponseEntity<HashMap<String, Object>> manejadorRecursoYaExiste(
            ResourceAlreadyExist e,
            HttpServletRequest request
    ){
        return generarRespuesta(
                HttpStatus.CONFLICT,
                "Recurso ya existe",
                e.getMessage(),
                request,
                null
        );
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorRecursoNoEncontrado(
            ResourceNotFoundException e,
            HttpServletRequest request
    ){
        return generarRespuesta(
                HttpStatus.NOT_FOUND,
                "Recurso no encontrado",
                e.getMessage(),
                request,
                null
        );
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<HashMap<String,Object>> errorValidacionEnPeticion(
            HandlerMethodValidationException e,
            HttpServletRequest request
    ) {
        //tarea, generar el objeto detalles
        //List<String> detalles=...
        //Lista que contiene todos los errores
        List<String> detalles = e.getParameterValidationResults().stream() //obtiene los parametros
                .flatMap(result -> result.getResolvableErrors().stream() //obtiene los errores
                        .map(error -> {
                            String nombre = result.getMethodParameter().getParameterName(); //obtiene el nombre del parametro
                            return (nombre != null ? nombre + ": " : "") //devuelve el  nombre del parametro
                                    + error.getDefaultMessage();
                        })
                )
                .toList();


        return generarRespuesta( HttpStatus.BAD_REQUEST,
                "Parametro de peticion incorrecto",
                "El/los parametros enviados no cumplen los requisitos",
                request,
                detalles);
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorNullPointerException(
            NullPointerException e,
            HttpServletRequest request
    ) {
        return generarRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Null Pointer Exception",
                "Ocurrió un error interno al intentar acceder a un objeto que no está inicializado.",
                request,
                List.of(e.getMessage() != null ? e.getMessage() : "Se intentó acceder a una referencia null")
        );
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorRecursoNoEncontrado(
            NoResourceFoundException e,
            HttpServletRequest request
    ) {
        return generarRespuesta(
                HttpStatus.NOT_FOUND,
                "Recurso no encontrado",
                "La ruta/página no existe",
                request,
                List.of(e.getResourcePath())
        );
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorMetodoNoPermitido(
            HttpRequestMethodNotSupportedException e,
            HttpServletRequest request
    ) {
        return generarRespuesta(
                HttpStatus.METHOD_NOT_ALLOWED,
                "Method Not Allowed",
                "Este metodo HTTP no corresponde a esta ruta",
                request,
                List.of(
                        "Método utilizado: " + request.getMethod(),
                        "Métodos permitidos: " + String.join(", ", e.getSupportedMethods())
                )
        );
    }

    @ExceptionHandler(MissingPathVariableException.class)
    public ResponseEntity<HashMap<String, Object>> manejadorVariableRutaFaltante(
            MissingPathVariableException e,
            HttpServletRequest request
    ) {
        return generarRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Missing Path Variable",
                "Falta una variable de ruta requerida para procesar la petición.",
                request,
                List.of(
                        "Variable faltante: " + e.getVariableName()
                )
        );
    }

    //-----------mensajes de BDD-----------------
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<HashMap<String,Object>> errorConstraintsBDD(
            HandlerMethodValidationException e,
            HttpServletRequest request
    ){
        List<String> detalles = e.getParameterValidationResults().stream()
                .flatMap(result -> result.getResolvableErrors().stream() //obtiene los errores
                        .map(error -> {
                            String nombre = result.getMethodParameter().getParameterName(); //obtiene el nombre del parametro
                            return (nombre != null ? nombre + ": " : "") //devuelve el  nombre del parametro
                                    + error.getDefaultMessage();
                        })
                )
                .toList();

        return generarRespuesta( HttpStatus.CONFLICT,
                "Error en integridad BDD",
                "Se violó una regla de la BDD",
                request,
                detalles);

    }

}