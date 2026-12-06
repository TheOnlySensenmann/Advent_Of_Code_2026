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

        for(var key : connections.keySet()){
            if(connections.get(key).size() == 2){
                cornerKey = key;


            }
        }

        map[0][0] = cornerKey;
        var it = connections.get(cornerKey).iterator();

        map[0][1] = it.next();
        map[1][0] = it.next();
        connections.get(map[0][1]).remove(cornerKey);
        connections.get(map[1][0]).remove(cornerKey);
        connections.get(cornerKey).clear();


        alg();

        int half = size/2;
        System.out.println(map[half][half]);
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
    }


}