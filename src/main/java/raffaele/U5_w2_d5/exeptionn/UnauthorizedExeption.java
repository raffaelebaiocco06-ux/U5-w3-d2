package raffaele.U5_w2_d5.exeptionn;

public class UnauthorizedExeption extends RuntimeException {
    public UnauthorizedExeption(String message) {
        super(message);
    }
}
