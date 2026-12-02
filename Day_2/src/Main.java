import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.*;

public class Main{
    public static void main(String[] args) throws Exception {
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('r', 7);
        map.put('o', 2);
        map.put('y', 3);
        map.put('g', 4);
        map.put('b', 5);
        map.put('v', 6);

        File file = new File("input.txt");
        BufferedReader br = new BufferedReader(new FileReader(file));

        char[] input = br.readLine().toCharArray();
        List<Character> sortedInput = new LinkedList<>();

        for(char i :input) sortedInput.add(i);

        sortedInput.sort(Comparator.comparingInt(map::get).reversed());

        int result = 0;

        int currentIndex = 1;

        for(char i: sortedInput){
            var index = map.get(i);
            int dif = index - currentIndex;
            currentIndex = index;

            dif += dif <= 0 ? 6 : 0;

            result += dif;
        }

        System.out.println(result);
    }
}
