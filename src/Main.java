public class Main {
    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();

        lista.add(10);
        lista.add(20);
        lista.add(30);
        lista.imprimir();
        System.out.println("Tamanho (size): " + lista.size());

        Nodo n = lista.get(1);
        System.out.println("Item no índice 1: " + (n != null ? n.getValor() : "null"));
        System.out.println("Item fora do limite (índice 5): " + lista.get(5));

        lista.add(0, 5);
        lista.add(2, 15);
        lista.imprimir();

        lista.remove(0);
        lista.remove(2);
        lista.imprimir();
        System.out.println("Novo tamanho: " + lista.size());
    }
}