public class ListaEncadeada {
    private Nodo primeiro;
    private int tamanho;

    public ListaEncadeada() {
        this.primeiro = null;
        this.tamanho = 0;
    }

    public int size() {
        return this.tamanho;
    }

    public void add(int elemento) {
        Nodo novo = new Nodo(elemento);

        if (this.primeiro == null) {
            this.primeiro = novo;
        } else {
            Nodo atual = this.primeiro;
            while (atual.getProx() != null) {
                atual = atual.getProx();
            }
            atual.setProx(novo);
        }
        this.tamanho++;
    }

    public Nodo get(int index) {
        if (index < 0 || index >= this.tamanho) {
            return null;
        }

        Nodo atual = this.primeiro;
        for (int i = 0; i < index; i++) {
            atual = atual.getProx();
        }
        return atual;
    }

    public boolean add(int index, int elemento) {
        if (index < 0 || index > this.tamanho) {
            return false;
        }

        Nodo novo = new Nodo(elemento);

        if (index == 0) {
            novo.setProx(this.primeiro);
            this.primeiro = novo;
        } else {
            Nodo anterior = this.get(index - 1);
            novo.setProx(anterior.getProx());
            anterior.setProx(novo);
        }

        this.tamanho++;
        return true;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= this.tamanho) {
            return false;
        }

        if (index == 0) {
            this.primeiro = this.primeiro.getProx();
        } else {
            Nodo anterior = this.get(index - 1);
            Nodo aRemover = anterior.getProx();
            anterior.setProx(aRemover.getProx());
        }

        this.tamanho--;
        return true;
    }

    public void imprimir() {
        Nodo atual = this.primeiro;
        System.out.print("[ ");
        while (atual != null) {
            System.out.print(atual.getValor() + " ");
            atual = atual.getProx();
        }
        System.out.println("]");
    }
}