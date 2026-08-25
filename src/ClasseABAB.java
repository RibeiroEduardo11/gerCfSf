import java.util.*;
public class ClasseABAB {
    public static void main(String[] Args) {
        ArrayList<Integer> lista;
        ArrayList<Integer> lista2;

        lista = new ArrayList<>(10);
        lista2 = new ArrayList<>(10);

        Random random = new Random();

        for(int i = 0; i<10; i++){
            int numAleatorio = random.nextInt(11);
            int numAleatorio2 = random.nextInt(11);
            lista.add(numAleatorio);
            lista2.add(numAleatorio2);
        }
        System.out.println(lista);
        System.out.println(elemRep1(lista));
        System.out.println(n0ocorrencias(lista, lista.get(2)));
        System.out.println(hasRepeat(lista));
        System.out.println(listRepeat(lista));
        System.out.println(uniaoL1L2(lista,lista2));
        System.out.println(intersecL1L2(lista,lista2));
    }
    public static int n0ocorrencias(ArrayList<Integer> l, Integer el){
        int n = 0;
        for (int i = 0; i<l.size(); i++){
            if (el.equals(l.get(i))){
                n++;
            }
        }
        return n;
    }
    public static boolean hasRepeat(ArrayList<Integer> l){
        for (int i = 0; i < l.size(); i++){
            for (int j = l.size()-1; j>i; j--){
                if (l.get(i).equals(l.get(j))){
                    return true;
                }
            }
        }
        return false;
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
    public static ArrayList<Integer> listRepeat (ArrayList<Integer> l){
        ArrayList<Integer> repeat = new ArrayList<>();
        if(!hasRepeat(l)){
            return repeat;
        }
        for (int i = 0; i < l.size(); i++){
            for (int j = l.size()-1; j>i; j--){
                if (l.get(i).equals(l.get(j))){
                    if(!repeat.contains(l.get(i))){
                        repeat.add(l.get(i));
                    }
                }
            }
        }
        return repeat;
    }
    public static ArrayList uniaoL1L2(ArrayList lista1, ArrayList lista2){
        ArrayList<Integer> listaU;
        listaU = new ArrayList<>();
        for (int i = 9; i > 0; i--) {
            listaU.add((Integer) lista1.get(i));
            if(!listaU.contains(lista2.get(i))){
                listaU.add((Integer) lista2.get(i));
            }
        }
        return listaU;
    }
    public static ArrayList intersecL1L2(ArrayList lista1, ArrayList lista2){
        ArrayList<Integer> listaU;
        listaU = new ArrayList<>();
        for (int i = 0; i < lista1.size(); i++) {
            if(lista1.get(i) == lista2.get(i)){
                listaU.add((Integer) lista1.get(i));
            }
        }
        return listaU;
    }
}