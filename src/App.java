// Nome: Heitor Afonso Vieira de Almeida
// Matrícula: 1261947346

public class App {
    public static void main(String[] args) throws Exception {
        int[] Array = {1,2,3,4,5};
        
        imprimirArray(Array);
    }

    public static void imprimirArray(int Array[]){
        for (int i = 0; i < Array.length; i++) {
            System.out.println(Array[i]);
        }
    }
}
