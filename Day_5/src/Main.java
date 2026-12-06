import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class Main {
    static Set<Integer> possibleOutcomes = new HashSet<>();
    static List<String> options;
    public static void main(String[] args) throws Exception{
        var br = new BufferedReader(new FileReader("input.txt"));

        var line = br.readLine();
        line = line.replace("[", "").replace("]", "");

        options = new ArrayList<>(Arrays.asList(line.split(" ")));

        recursion(new LinkedList<>());

        long res = 0;
        for(var i : possibleOutcomes) res += i;
        System.out.println(res);
    }

    private static void recursion(List<String> currentButtons) throws Exception {
        if (!possibleOutcomes.add(calculateOutcome(currentButtons))) return;


        for(var button: options){
            currentButtons.add(button);
            recursion(currentButtons);
            currentButtons.removeLast();
        }
    }

    private static int calculateOutcome(List<String> buttonsPressed) throws Exception {
        int res = 0;
        for(String button : buttonsPressed){
            int resOfCurrent = doButtonAction(button, res);
            if(String.valueOf(resOfCurrent).length() <= 4) res = resOfCurrent;
        }
        return res;
    }

    private static int doButtonAction(String button, int current) throws Exception {
        if(button.length() == 1){
            return Integer.parseInt(String.valueOf(current) + button);
        } else if(button.startsWith("*")) {
            return current* Integer.parseInt(String.valueOf(button.charAt(1)));
        } else if(button.startsWith("/")){
            if(current == 0) return 0;
            return current / Integer.parseInt(String.valueOf(button.charAt(1)));
        } else if(button.charAt(1) == '-'){
            return Integer.parseInt(String.valueOf(current).replace(button.charAt(0), button.charAt(3)));
        } else if(button.equals("oct")){
            return Integer.parseInt(Integer.toOctalString(current));
        } else if(button.equals("bksp")){
            if(current < 10) return 0;
            return Integer.parseInt(String.valueOf(current).substring(0, String.valueOf(current).length() - 1));
        } else {
            throw new Exception("uncovered Action occurred");
        }
    }
}