import java.util.*;
public class ClasseABAB {
    public static void main(String[] Args) {
        ArrayList<Integer> lista;
        ArrayList<Integer> lista2;

        lista = new ArrayList<>(10);
        lista2 = new ArrayList<>(10);

        Random random = new Random();

        for(int i = 0; i<10; i++){
            int numAleatorio = random.nextInt(100);
            int numAleatorio2 = random.nextInt(100);
            lista.add(numAleatorio);
            lista2.add(numAleatorio2);
        }
        System.out.println(lista);
        System.out.println(elemRep1(lista));
        }
    public static int elemRep1(ArrayList lista){
        int cont = 0;
        for(int i = 0; i<lista.size(); i++){
            for(int j = i+1; j<lista.size(); j++){
                if(lista.get(i).equals(lista.get(j))){
                    cont++;
                }
            }
        }
        return cont;
    }

}