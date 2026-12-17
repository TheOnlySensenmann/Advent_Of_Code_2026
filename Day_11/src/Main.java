import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class Main {

    private static List<String> input = new LinkedList<>();
    private static long accumulator = 2026;

    public static void main(String[] args) {
        try {
            var br = new BufferedReader(new FileReader("test.txt"));
            while (br.ready()) {
                input.add(br.readLine());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (var s : input) {
            calculateLine(s);
        }

        System.out.println(accumulator);
    }

    private static void calculateLine(String line) {
        if (line.contains("if") && !calculateCondition(line.substring(line.indexOf("if acc ") + 7))) return;
        line = line.split(" if ")[0].substring(6);
        var elements = line.contains("+") ? line.split(" \\+ ") : line.split(" - ");
        var number = elements[0].equals("acc") ? Long.parseLong(elements[1]) : Long.parseLong(elements[0]);

        if (line.contains("+")) {
            accumulator += number;
        } else if (line.startsWith("acc")) {
            accumulator -= number;
        } else {
            accumulator = number - accumulator;
        }
    }

    private static boolean calculateCondition(String condition) {
        var number = Long.parseLong(condition.substring(2));
        if (condition.charAt(0) == '<') {
            return accumulator < number;
        } else return accumulator > number;
    }
}