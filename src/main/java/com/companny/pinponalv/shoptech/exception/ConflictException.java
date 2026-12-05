package com.companny.pinponalv.shoptech.exception;

/*Se lanza cuando la peticion esta bien escrita pero choca con los datos que ya existen
 * o con una regla de negocio. Por ejemplo:
 * - crear una categoria con un nombre repetido
 * - borrar una categoria que todavia tiene productos
 * - registrar una segunda direccion para el mismo usuario
 *
 * El GlobalExceptionHandler la atrapa y la convierte en un 409 Conflict.
 * Al heredar de RuntimeException tambien provoca rollback en los metodos @Transactional.*/
public class ConflictException extends RuntimeException {
    //el mensaje llega tal cual al cliente, por eso no debe incluir datos sensibles
    public ConflictException(String message) {
        super(message);
    }
}
