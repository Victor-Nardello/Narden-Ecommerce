package br.com.narden.ecommerce.userexception;

public class ProductNotFound extends Exception {

    public ProductNotFound(String message) {
        super(message);
    }
}
