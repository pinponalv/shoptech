package com.companny.pinponalv.shoptech.exception;

/*Se lanza cuando se busca algo que no existe (producto, categoria, usuario, etc).
 * Por si sola no devuelve ningun codigo HTTP: el GlobalExceptionHandler la atrapa
 * y la convierte en un 404 Not Found.
 *
 * Hereda de RuntimeException (excepcion no verificada), por eso:
 * - no hace falta declararla con throws ni envolverla en try/catch
 * - @Transactional de Spring hace rollback automaticamente cuando se lanza
 *
 * Ejemplo de uso en un service:
 * productRepository.findById(id)
 *         .orElseThrow(() -> new ResourceNotFoundException("Product not found"));*/
public class ResourceNotFoundException extends RuntimeException {
    //el mensaje se le pasa a la clase padre y despues se lee con getMessage()
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
