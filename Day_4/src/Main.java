import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;

public class Main{
    private static List<TreeSet<String>> options = new LinkedList<>();
    private static final String chars = "roygbv";

    public static void main(String[] args) throws Exception{
        List<String> input = new ArrayList<>();
        var bf = new BufferedReader(new FileReader("input.txt"));
        while (bf.ready()) input.add(bf.readLine());

        var res = 0;

        for(String i : input) res += findMinimumOperations(i);

        System.out.println(res);
    }

    private static int findMinimumOperations(String line){
        for(int i = 1; true; i++){
            var possibilities = calcPossibilities(i);
            for(var possibility: possibilities){
                if (checkRight(line, possibility)) return i;
            }
        }
    }

    private static boolean checkRight(String line, String compare) {
        for(int i = 0; i< line.length(); i++){
            if(!(line.charAt(i) == '?' || line.charAt(i) == compare.charAt(i % compare.length()))) return false;
        }
        return true;
    }

    private static TreeSet<String> calcPossibilities(int number){
        if(number == 0) {
            options.add(new TreeSet<>());
            options.getFirst().add("");
        }
        if(options.size() > number) return options.get(number);

        var setBefore = calcPossibilities(number -1);
        options.add(new TreeSet<>());
        for(var string : setBefore){
            for(char i : chars.toCharArray()){
                options.get(number).add(string.concat(String.valueOf(i)));
            }
        }
        return options.get(number);
    }
}