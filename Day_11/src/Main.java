import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {

    private static List<Calculate> input = new ArrayList<>();
    private static long accumulator = 2026;

    public static void main(String[] args) {
        try {
            var br = new BufferedReader(new FileReader("test.txt"));
            while (br.ready()) {
                var line = br.readLine();
                Condition condition = line.contains("if") ? new Condition(line.split("if acc ")[1]) : null;
                line = line.split(" if acc ")[0];
                var plus = line.contains("+");
                var number = plus ?
                        Integer.parseInt(line.substring(12)) :
                        Integer.parseInt(line.substring(6, line.indexOf('-') - 1));
                input.add(new Calculate(plus,number,condition));
            }
            input = input.reversed();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        int result = 0;



        System.out.println(result);
    }


    private static void
}