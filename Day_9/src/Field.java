import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Field {
    private Map<Coordinate, Character> coordinates = new HashMap<Coordinate, Character>();
    private int height;
    private int width;

    public Field(String input){
        var split = input.split("\r\n");
        var charMap = new char[split.length][];

        for(int i = 0; i<split.length; i++){
            charMap[i] = split[i].toCharArray();
            for(int j = 0; j < charMap[i].length; j++){
                if(charMap[i][j] != '.'){
                    coordinates.put(new Coordinate(i, j), charMap[i][j]);
                }
            }
        }

        height = charMap.length;
        width = charMap[0].length;
    }

    @Override
    public String toString(){
        char[][] arr = new char[height][width];{
            for(var coordinate : coordinates.keySet()){
                arr[coordinate.getI()][coordinate.getJ()] = coordinates.get(coordinate);
            }
        }

        StringBuilder sb = new StringBuilder();

        for(var col : arr){
            for(var el : col){
                sb.append(el).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public Character getCharacter(Coordinate c){
        if(c.getI() >= height || c.getI() < 0 || c.getJ() >= width || c.getJ() < 0) return '#';
        if(coordinates.containsKey(c)) return coordinates.get(c);
        return '.';
    }

    public void add(Coordinate c, char i){
        coordinates.put(c,i);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public long calculateResult() {
        long res = 0;

        for(var coordinate : coordinates.keySet()){
            if(coordinates.get(coordinate) == '#') continue;
            long currentPrintTime = 1;
            currentPrintTime += coordinate.getI();
            currentPrintTime += coordinate.getJ()* 1000L;
            currentPrintTime *= getPrintTimeFromChar(coordinates.get(coordinate));

            res += currentPrintTime;
        }
        return res;
    }
    private static int getPrintTimeFromChar(char c){
        return switch (c){
            case '|' -> 2;
            case '-' -> 3;
            case 'F' -> 5;
            case '7' -> 7;
            case 'L' -> 11;
            case 'J' -> 13;

            default -> -1;
        };
    }
}
