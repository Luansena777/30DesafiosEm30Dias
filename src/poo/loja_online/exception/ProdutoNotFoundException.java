package poo.loja_online.exception;

public class ProdutoNotFoundException extends RuntimeException{
    public ProdutoNotFoundException(String message) {
        super(message);
    }
}
