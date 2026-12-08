import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Main {
    static Map<String, String> input = new HashMap<>();
    static Map<String, Coordinates> results = new HashMap<>();
    public static void main(String[] args) throws Exception {
        try {
            var br = new BufferedReader(new FileReader("input.txt"));
            while (br.ready()){
                var line = br.readLine();

                var point = line.substring(0, line.indexOf(' '));
                var description = line.substring(line.indexOf(' ')).substring(4);

                input.put(point, description);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(calcPoint("JQ"));
    }

    private static Coordinates calcPoint(String toCalc) throws Exception {
        if(results.containsKey(toCalc)) return results.get(toCalc);
        var instructions = input.get(toCalc);
        if(instructions == null) throw new Exception("could not get: " + toCalc);
        Coordinates res;
        if(instructions.startsWith("at ")){
            var numbers =instructions.substring(3).split(",");

            var x = Integer.parseInt(numbers[0]);
            var y = Integer.parseInt(numbers[1]);

            res = new Coordinates(x,y);
        } else if(instructions.startsWith("between ")){
            var pointOne = instructions.substring(8, instructions.indexOf(' ',8));
            var pointTwo = instructions.substring(instructions.indexOf('d') + 2);

            var coordsOne = calcPoint(pointOne);
            var coordsTwo = calcPoint(pointTwo);

            if(coordsOne == null || coordsTwo == null) throw new Exception("i am stupid");

            var difX = Math.abs(coordsOne.getX() - coordsTwo.getX())/2;
            var difY = Math.abs(coordsOne.getY() - coordsTwo.getY())/2;

            res = new Coordinates(coordsOne.getX() > coordsTwo.getX() ? coordsOne.getX() - difX : coordsTwo.getX() - difX, coordsOne.getY() > coordsTwo.getY() ? coordsOne.getY() - difY : coordsTwo.getY() - difY);
        } else {
            var split = instructions.split(" from ");
            var numbers = split[0].split(",");
            var point = calcPoint(split[1]);

            if(point == null) throw new Exception("i am even more stupid");

            res = new Coordinates(point.getX() + Integer.parseInt(numbers[0]), point.getY() + Integer.parseInt(numbers[1]));
        }
        results.put(toCalc, res);
        return res;
    }
}