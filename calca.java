package Bridge;

public class calca extends Roupa{
    public calca(Cor cor) {
        super(cor);
    }
    @Override
    public void imprimir(){
        System.out.println("Calça cor " + cor.aplicarcor());
    }
}
