package Bridge;

public class BridgeDemo {
    public static void main(String[] args){
        Roupa camisaPreta = new Camisa(new Preto());
        Roupa calcaAmerela = new calca(new Amarelo());

        camisaPreta.imprimir();
        calcaAmerela.imprimir();
    }
}
