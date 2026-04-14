public class exerc1 {
    public static void main() {
        int[] vetor = {1,2};
        System.out.println(somaRecur(vetor, 0));
    }

    public static int somaInt(int[] vetor){
        int sum = 0;
        for(int i=0;i<vetor.length;i++){
            sum += vetor[i];
        }
        return sum;
    }

    public static int somaRecur(int[] vetor, int indice){
        if(indice == vetor.length){
            return 0;
        }
        return vetor[indice] + somaRecur(vetor, indice + 1);
    }

   public static int potencia(int x, int n){
        if(n == 0){
            return 1;
        }

        return x*potencia(x,n-1);
    }

}
