import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    private static Field field;

    public static void main(String[] args){
        try {
            var br = new BufferedReader(new FileReader("input.txt"));
            field = new Field(br.readAllAsString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        while (goOver()){
        }

        System.out.println(field.calculateResult());
    }

    private static boolean goOver(){
        boolean changed = false;
        Coordinate coordinate = new Coordinate(0,-1);

        for(int i = 0; i< field.getHeight()*field.getWidth(); i++){
            coordinate.goStep(field.getWidth());
            if(field.getCharacter(coordinate) != '.')continue;
            var left = checkLeft(coordinate);
            var right = checkRight(coordinate);
            var top = checkTop(coordinate);
            var bottom = checkBottom(coordinate);

            List<Type> list = new LinkedList<>();
            list.add(left);
            list.add(right);
            list.add(bottom);
            list.add(top);

            Set<Integer> unknown = new HashSet<>();
            Set<Integer> connect = new HashSet<>();
            Set<Integer> unConnect = new HashSet<>();

            for(int j = 0; j<list.size(); j++){
                switch (list.get(j)){
                    case UNKNOWN -> unknown.add(j);
                    case CONNECTABLE -> connect.add(j);
                    case UNCONNECTABLE -> unConnect.add(j);
                }
            }

            char c;
            if(connect.size() == 2){
                c = getCharFromConnections(connect);
            } else if(connect.size() == 1 && unknown.size() == 1){
                connect.addAll(unknown);
                c = getCharFromConnections(connect);
            }else if(unknown.size() == 2 && unConnect.size() == 2){
                c = getCharFromConnections(unknown);
            } else continue;

            field.add(coordinate.clone(), c);
            changed = true;
        }

        return changed;
    }

    private static char getCharFromConnections(Set<Integer> indexes){
        if(indexes.contains(0)){
            if(indexes.contains(1)){
                return '-';
            } else if(indexes.contains(2)){
                return '7';
            } else if(indexes.contains(3)){
                return 'J';
            }
        }
        if(indexes.contains(1)){
            if(indexes.contains(2)){
                return 'F';
            } else if(indexes.contains(3)){
                return 'L';
            }
        }
        return '|';
    }

    private static Type checkLeft(Coordinate c){
        Coordinate point = new Coordinate(c.getI(), c.getJ() - 1);
        char character = field.getCharacter(point);
        if(character == '.') return Type.UNKNOWN;
        else if (character == '-' || character == 'F' || character == 'L') return Type.CONNECTABLE;
        else return Type.UNCONNECTABLE;
    }
    private static Type checkRight(Coordinate c){
        Coordinate point = new Coordinate(c.getI(), c.getJ() + 1);
        char character = field.getCharacter(point);
        if(character == '.') return Type.UNKNOWN;
        else if (character == '-' || character == '7' || character == 'J') return Type.CONNECTABLE;
        else return Type.UNCONNECTABLE;
    }
    private static Type checkTop(Coordinate c){
        Coordinate point = new Coordinate(c.getI() - 1, c.getJ());
        char character = field.getCharacter(point);
        if(character == '.') return Type.UNKNOWN;
        else if (character == '|' || character == 'F' || character == '7') return Type.CONNECTABLE;
        else return Type.UNCONNECTABLE;
    }
    private static Type checkBottom(Coordinate c){
        Coordinate point = new Coordinate(c.getI() + 1, c.getJ());
        char character = field.getCharacter(point);
        if(character == '.') return Type.UNKNOWN;
        else if (character == '|' || character == 'L' || character == 'J') return Type.CONNECTABLE;
        else return Type.UNCONNECTABLE;
    }
}