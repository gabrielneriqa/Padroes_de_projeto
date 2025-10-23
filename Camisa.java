package Bridge;

public class Camisa extends Roupa {

    public Camisa(Cor cor) {
        super(cor);
    }

    @Override
    public void imprimir() {
        System.out.println("Camisa cor " + cor.aplicarcor());
    }
}
