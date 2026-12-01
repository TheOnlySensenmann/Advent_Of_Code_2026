import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.*;

public class Main{
    public static void main(String[] args) throws Exception {
        LinkedList<Integer> input = new LinkedList<Integer>();

        File file = new File("input.txt");
        BufferedReader br = new BufferedReader(new FileReader(file));
        while(br.ready()){
            input.add(Integer.parseInt(br.readLine()));
        }

        TreeMap<Integer,Integer> map = new TreeMap<>();
        for(Integer i : input){
            if(map.containsKey(i)){
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }

        List<Pair> pairs = new LinkedList<>();

        for(Integer key : map.keySet()){
            pairs.add(new Pair(map.get(key), key));
        }

        Collections.sort(pairs);

        int result = 1;

        for(int i = 0; i<3; i++){
            result*=pairs.get(i).b;
        }

        System.out.println(result);
    }
}
