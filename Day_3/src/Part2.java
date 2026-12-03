import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.*;

public class Part2{

    static List<Position> inputAsList = new ArrayList<>();
    static List<char[]> input = new ArrayList<>();
    public static void main(String[] args) throws Exception{
        var br = new BufferedReader(new FileReader("input.txt"));

        while(br.ready()){
            input.add(br.readLine().toCharArray());
        }



        int res = 0;

        for(int i = 0; i< input.size(); i++){
            for (int j = 0; j < input.get(i).length; j++) {
                if(input.get(i)[j] != '#') continue;
                inputAsList.add(new Position(i,j));
            }
        }

        for(int i = 0; i< inputAsList.size(); i++){
            var candidates = getCandidates(inputAsList.get(i));

            for(var candidate : candidates){
                if (checkConnection(inputAsList.get(i), candidate)) res++;
            }
        }


        System.out.println(res);
    }

    private static List<Position> getCandidates(Position position){
        var res = new LinkedList<Position>();

        for(var indexPos : inputAsList){
            if(indexPos.getI() >= position.getI() && indexPos.getJ() > position.getJ()) res.add(indexPos);
        }
        return res;
    }



    private static boolean checkConnection(Position startingPosition, Position firstCorner){
        int difI = firstCorner.getI() - startingPosition.getI();
        int difJ = firstCorner.getJ() - startingPosition.getJ();

        if (startingPosition.getI() + difJ < 0 || startingPosition.getI() + difJ >= input.size() ||
                startingPosition.getJ() - difI < 0 || startingPosition.getJ() - difI >= input.getFirst().length ||
                firstCorner.getI() + difJ < 0 || firstCorner.getI() + difJ >= input.size() ||
                firstCorner.getJ() - difI < 0 || firstCorner.getJ() - difI >= input.getFirst().length) {
            return false;
        }

        return input.get(startingPosition.getI() + difJ)[startingPosition.getJ() - difI] == '#' && input.get(firstCorner.getI() + difJ)[firstCorner.getJ() - difI] == '#';
    }
}