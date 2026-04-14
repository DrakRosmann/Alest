public class atvAlest {
    static void main() {
        Lista list = new Lista();
        list.popular(100);

        System.out.println(list.busca(10));
        System.out.println("------------------------");
        list.printLista();
        System.out.println();
        System.out.println("------------------------");
        list.subLista(20).printLista();
        System.out.println();
        System.out.println("------------------------");
        System.out.println(list.procuraPares(40));

    }
}


class No{
    int dado;
    No anter;
    No prox;

    No(int dado){
        this.dado = dado;
        this.anter = null;
        this.prox = null;
    }
}

class Lista{
    No head;
    No tail;
    int tamanho;
    Lista(){
        head = null;
        tail = null;
        tamanho = 0;
    }
    void inserirFim(int dado){
        No novoNo = new No(dado);
        if (head == null){
            head = novoNo;
        }else {
            tail.prox = novoNo;
            novoNo.anter = tail;
        }
        tail = novoNo;
        tamanho++;
    }
    void inserirInicio(int dado){
        No novoNo = new No(dado);
        if (tail == null){
            head = novoNo;
            tail = novoNo;
        }else {
            head.anter = novoNo;
            novoNo.prox = head;
            head = novoNo;
        }
        tamanho++;
    }

    void inserir_posicao(int valor, int posi){
        if(posi==0) {
            inserirInicio(valor);
            return;
        }
        else if (posi == tamanho) {
            inserirFim(valor);
            return;
        } else if (posi>tamanho) {
            System.out.println("Posição errada.");
        }

        No novoNodo = new No(valor);
        No atual = head;
        for (int i=0;i<posi;i++){
            atual = atual.prox;
        }

        novoNodo.prox = atual;
        novoNodo.anter = atual.anter;
        atual.anter.prox = novoNodo;
        atual.anter = novoNodo;
        tamanho++;
    }

    void remover_posicao(int posi){
        if(posi==0){
            removerInicio();
            return;
        } else if (posi==tamanho) {
            removerFim();
            return;
        }
        No atual=head;
        for (int i=0;i<posi;i++){
            atual = atual.prox;
        }

        atual.prox.anter = atual.anter;
        atual.anter.prox = atual.prox;
        tamanho--;
    }

    void remover_item(int valor){
        remover_posicao(busca(valor));
    }

    int busca(int valor){
        No atual = head;
        for (int i=0;i<tamanho;i++){
            if (atual.dado==valor) return i;
            else {
                atual = atual.prox;
            }
        }
        return -1;
    }
    void printListaInverso(){
        No atual = tail;
        for (int i = tamanho;i > 0;i--){
            System.out.printf("%d ",atual.dado);
            atual = atual.anter;
        }
    }
    void printLista(){
        No atual = head;
        for (int i = 0;i<tamanho;i++){
            System.out.printf("%d ",atual.dado);
            atual = atual.prox;
        }
    }

    void removerInicio(){
        head = head.prox;
        tamanho--;
    }

    void removerFim(){
        tail = tail.anter;
        tamanho--;
    }

    void popular(int n){
        for (int i=0;i<=n;i++){
            int random = (int)(Math.random() * 101);
            inserirFim(random);
        }
    }

    boolean procuraPares(int n) {
        No atual = head;

        for (int i=0;i<tamanho;i++) {
            No at = head;
            for (int j=0;j<tamanho;j++){
                if (atual == null || at == null){
                    return false;
                }else if(atual != at){
                    if (atual.dado+at.dado == n) return true;
                }
                at = at.prox;
            }
            atual = atual.prox;
        }

        return false;
    }
    Lista subLista(int n){
        Lista sub = new Lista();
        No atual = head;
        while (atual != null){
            if (atual.dado <= n){
                sub.inserirFim(atual.dado);
            }
            atual = atual.prox;
        }
        return sub;
    }
}
