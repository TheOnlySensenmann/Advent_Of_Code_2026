import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main{
    static Map<Integer, Set<Integer>> connections = new HashMap<>();
    static int[][] map;

    public static void main(String[] args) throws Exception{
        Map<Integer, Set<Integer>> input = new HashMap<>();

        var br = new BufferedReader(new FileReader("input.txt"));

        while(br.ready()){
            var line = br.readLine().split("-");
            var values = line[1].split(",");
            Set<Integer> set = new HashSet<>();
            for(var value : values) set.add(Integer.parseInt(value));
            input.put(Integer.parseInt(line[0]), set);
        }

        connections.putAll(input);

        for(var key : input.keySet()){
            for(var value : input.get(key)){
                if(!connections.containsKey(value)) connections.put(value, new HashSet<>());
                connections.get(value).add(key);
            }
        }

        int size = (int)Math.sqrt(connections.size());

        map = new int[size][size];

        int cornerKey = -1;

        var copy = cloneConnections(connections);

        for(var key : connections.keySet()){
            if(connections.get(key).size() == 2){
                for(int i = 0; i < 2; i++){
                    cornerKey = key;

                    map[0][0] = cornerKey;
                    var it = connections.get(cornerKey).iterator();

                    map[i][1 - i] = it.next();
                    map[1 - i][i] = it.next();
                    connections.get(map[i][1 - i]).remove(cornerKey);
                    connections.get(map[1 - i][i]).remove(cornerKey);
                    connections.get(cornerKey).clear();

                    alg();

                    var coordinatesOfOne = findInMap(1);
                    var coordinatesTwo = findInMap(2);
                    var coordinatesThree = findInMap(3);

                    var diffY = 30 - Math.abs((map.length - 1) - coordinatesOfOne[0]);
                    var diffX = 47 - coordinatesOfOne[1];

                    var diffY2 = 59 - Math.abs((map.length - 1) - coordinatesTwo[0]);
                    var diffY3 = 35 - Math.abs((map.length - 1) - coordinatesThree[0]);

                    if(29 - coordinatesTwo[1] == diffX && diffY2 == diffY && 56 - coordinatesThree[1] == diffX && diffY3 == diffY){
                        var resultCoordinates = findInMap(2026);
                        System.out.println(resultCoordinates[1] + diffX + "," + (diffY + Math.abs((map.length - 1) - resultCoordinates[0])));
                        System.exit(0);
                    }

                    connections = cloneConnections(copy);
                    map = new int[size][size];
                }

            }
        }



        int half = size/2;
        System.out.println(map[half][half]);
    }

    private static Map<Integer, Set<Integer>> cloneConnections(Map<Integer, Set<Integer>> toClone) {
        var newMap = new HashMap<Integer, Set<Integer>>();

        for(var key : toClone.keySet()){
            newMap.put(key, new HashSet<>());
            for(var item : toClone.get(key)){
                newMap.get(key).add(item);
            }
        }

        return newMap;
    }


    private static int[] findInMap(int toFind) throws Exception{
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if(map[i][j] == toFind) return new int[]{i,j};
            }
        }
        throw new Exception("number not found");
    }

    private static void alg() {
        for(int currentIndex = 1; currentIndex < map.length - 1; currentIndex++){
            for(int j = 0; j<= currentIndex; j++){
                var currentKey = map[j][currentIndex - j];
                if(connections.get(currentKey).size() == 1){
                    var toSet = connections.get(currentKey).iterator().next();
                    map[j + 1][currentIndex - j] = toSet;

                    connections.get(currentKey).remove(toSet);
                    connections.get(toSet).remove(currentKey);
                } else {
                    var candidates = connections.get(map[j + 1][currentIndex - j - 1]);
                    for(var candidate : candidates){
                        if(connections.get(currentKey).contains(candidate)){
                            map[j + 1][currentIndex - j] = candidate;
                            connections.get(candidate).remove(currentKey);
                            connections.get(currentKey).remove(candidate);
                            break;
                        }
                    }
                    var toSet = connections.get(currentKey).iterator().next();
                    map[j][currentIndex - j + 1] = toSet;
                    connections.get(currentKey).remove(toSet);
                    connections.get(toSet).remove(currentKey);
                }
                if(currentIndex - j > 0){
                    var nodeOne = map[j + 1][currentIndex - j];
                    var nodeTwo = map[j + 1][currentIndex - j - 1];

                    connections.get(nodeOne).remove(nodeTwo);
                    connections.get(nodeTwo).remove(nodeOne);
                }
            }
        }
        int max = map.length - 1;
        for(int i = 0; i < map.length - 1; i++){
            for(int j = 0; i + j < map.length - 1; j++){
                var currentKey = map[i + j][max - j];
                if(connections.get(currentKey).size() == 1){
                    var toSet = connections.get(currentKey).iterator().next();
                    map[i + j + 1][max - j] = toSet;

                    connections.get(currentKey).remove(toSet);
                    connections.get(toSet).remove(currentKey);
                }
                if(true){
                    var nodeOne = map[i + j + 1][max - j];
                    var nodeTwo = map[j + i + 1][max - j - 1];

                    connections.get(nodeOne).remove(nodeTwo);
                    connections.get(nodeTwo).remove(nodeOne);
                }
            }
        }
    }


}