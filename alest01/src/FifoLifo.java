public class FifoLifo {
    static void main() {
        ListFifo list = new ListFifo();
        list.adicionarFifo(10);
        list.adicionarFifo(20);
        list.adicionarFifo(30);
        list.adicionarFifo(40);
        list.printFifo();
        System.out.println();
        System.out.println(list.removerFifo());
        list.printFifo();
        System.out.println();
        System.out.println(list.removerFifo());
        list.printFifo();
    }
}

// ------- FIFO (FILA) -------
class NodeFifo{
    int dado;
    NodeFifo prox;
    NodeFifo ant;
    NodeFifo(int dado){
        this.dado = dado;
        prox = null;
        ant = null;
    }
}

class ListFifo{
    NodeFifo head;
    NodeFifo tail;
    ListFifo(){
        head = null;
        tail = null;
    }
    void adicionarFifo(int dado){
        NodeFifo novo = new NodeFifo(dado);
        if (tail == null){
            head = novo;
        }else {
            novo.ant = tail;
            tail.prox = novo;
        }
        tail = novo;
    }
    int removerFifo(){
        int dado = tail.dado;
        tail = tail.ant;
        return dado;
    }
    void printFifo(){
        NodeFifo atual = head;
        while (atual != null){
            System.out.printf("%d ", atual.dado);
            atual = atual.prox;
        }
    }
}

// ------- LIFO (PILHA) -------
class NodeLifo{
    int dado;
    NodeLifo prox;
    NodeLifo(int dado){
        this.dado = dado;
        prox = null;
    }
}

class ListLifo{
    NodeLifo head;
    ListLifo(){
        head = null;
    }
    void adicionarLifo(int dado){
        NodeLifo atual = new NodeLifo(dado);
        head.prox = atual;
        head = atual;
    }

    int removerLifo(){
        int dado = head.dado;
        head = head.prox;
        return dado;
    }
    void printList(){
        NodeLifo atual = head;
        while (atual != null){
            System.out.printf("%d ",atual.dado);
            atual = atual.prox;
        }
    }
}
