package mx.unam.dgtic.exception;

public class ResourceAlreadyExist extends RuntimeException {
    public ResourceAlreadyExist(String message) {
        super(message);
    }
    public ResourceAlreadyExist() {
        super("Este recurso ya existe");
    }
}
