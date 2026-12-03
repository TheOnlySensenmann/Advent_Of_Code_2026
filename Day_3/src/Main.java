import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static final int[][] dirs = {
            {0,1},
            {1,0},
            {0,-1},
            {-1,0},
    };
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

                for(int length = 1; i + length < input.size() && j + length < input.getFirst().length; length++){
                    res += checkConnection(new int[]{i,j}, length) ? 1 : 0;
                }
            }
        }

        System.out.println(res);
    }

    private static boolean checkConnection(int pos[], int length){
        return input.get(pos[0] + length)[pos[1]] == '#' && input.get(pos[0])[pos[1] + length] == '#' && input.get(pos[0] + length)[pos[1] + length] == '#';
    }
}