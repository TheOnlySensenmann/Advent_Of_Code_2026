import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    static List<String> listInput = new ArrayList<>();
    static Map<String, String> mapInput = new HashMap<>();
    static Map<String, Coordinates> results = new HashMap<>();
    static List<String> currentlyCalc = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        try {
            var br = new BufferedReader(new FileReader("input.txt"));
            while (br.ready()){
                var line = br.readLine();

                var point = line.substring(0, line.indexOf(' '));
                var instructions = line.substring(line.indexOf(' ')).substring(4);

                mapInput.put(point, instructions);

                listInput.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        //System.out.println(calcPoint("GBJ"));
        Test.test();
    }

    private static Coordinates calcPoint(String toCalc) throws Exception {
        System.out.println(toCalc);
        if(results.containsKey(toCalc)){
            return results.get(toCalc);
        }

        var instructions = mapInput.get(toCalc);
        Coordinates res;
        if(instructions == null) {
            res = calcPointWithoutInformation(toCalc);
        } else {
            res = calc(instructions);
            if(res == null) res = calcPointWithoutInformation(toCalc);
        }

        results.put(toCalc, res);
        return res;
    }

    private static Coordinates calc(String instructions) throws Exception {
        if(currentlyCalc.contains(instructions)) return null;
        currentlyCalc.add(instructions);
        Coordinates res = null;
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

            if (coordsOne != null && coordsTwo != null) {
                var difX = Math.abs(coordsOne.getX() - coordsTwo.getX())/2;
                var difY = Math.abs(coordsOne.getY() - coordsTwo.getY())/2;

                res = new Coordinates(coordsOne.getX() > coordsTwo.getX() ? coordsOne.getX() - difX : coordsTwo.getX() - difX, coordsOne.getY() > coordsTwo.getY() ? coordsOne.getY() - difY : coordsTwo.getY() - difY);
            }


        } else {
            var split = instructions.split(" from ");
            var numbers = split[0].split(",");
            var point = calcPoint(split[1]);

            if(point != null){

                res = new Coordinates(point.getX() + Integer.parseInt(numbers[0]), point.getY() + Integer.parseInt(numbers[1]));
            }
        }
        currentlyCalc.remove(instructions);
        return res;
    }

    private static Coordinates calcPointWithoutInformation(String toCalc) throws Exception{
        Coordinates res = null;
        List<String> possibleStrings = new ArrayList<>();
        for(var line : listInput){
            if(((" ") + line + " ").contains(" " + toCalc + " ")){
                possibleStrings.add(line);
            }
        }
        for(var line : possibleStrings){
            var point = line.substring(0, line.indexOf(' '));
            var description = line.substring(line.indexOf(' ')).substring(4);

            if(currentlyCalc.contains(line))continue;
            currentlyCalc.add(line);

            res = point.equals(toCalc) ? calc(description) : reverseCalc(toCalc, description, point);
            currentlyCalc.remove(line);
            if(res != null) return res;
        }

        return res;
    }

    private static Coordinates reverseCalc(String toCalc, String instructions, String currentCalced) throws Exception {
        if(instructions.startsWith("between ")){
            var pointOne = instructions.substring(8, instructions.indexOf(' ',8));
            var pointTwo = instructions.substring(instructions.indexOf('d') + 2);

            var resultCoords = calcPoint(currentCalced);
            Coordinates secondCoordsNeeded;
            if(toCalc.equals(pointOne)){
                secondCoordsNeeded = calcPoint(pointTwo);
            } else if(toCalc.equals(pointTwo)){
                secondCoordsNeeded = calcPoint(pointOne);
            } else {
                throw new Exception("error in reverse calc with line: " + instructions + " and toCalced: " + toCalc +  " currentCalced: " + currentCalced);
            }

            if(resultCoords == null || secondCoordsNeeded == null) return null;

            var diffX = resultCoords.getX() - secondCoordsNeeded.getX();
            var diffY = resultCoords.getY() - secondCoordsNeeded.getY();

            return new Coordinates(resultCoords.getX() + diffX, resultCoords.getY() + diffY);
        } else {
            var split = instructions.split(" from ");
            var numbers = split[0].split(",");
            var point = calcPoint(currentCalced);

            var difX = Integer.parseInt(numbers[0])*-1;
            var difY = Integer.parseInt(numbers[1])*-1;

            if(point == null) return null;

            return new Coordinates(point.getX() + difX, point.getY() + difY);
        }
    }
}