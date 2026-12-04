import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args) throws Exception{
        var bf = new BufferedReader(new FileReader("input.txt"));
        String line = bf.readAllAsString();
        line = line.replace("\n", "");

        var res = 0;

        res += findMinimumOperations(line);

        System.out.println(res);
    }

    private static int findMinimumOperations(String line){
        for(int i = 1; i < line.length(); i++){
            if(checkChunk(line, i)) return i;
        }
        System.out.println("An error occured");
        System.exit(11);
        return -1;
    }

    private static boolean checkChunk(String line, int number) {
        List<String> chunk = new ArrayList<>();
        for(int i = 0; i< line.length(); i+= number){
            if (i + number >= line.length()){
                chunk.add(line.substring(i) + "?".repeat(number - line.length() + i));
                break;
            } else {
                chunk.add(line.substring(i, i + number));
            }
        }

        char[] sequence = chunk.getFirst().toCharArray();

        for(int i = 1; i< chunk.size(); i++){
            for (int j = 0; j < sequence.length; j++) {
                if(chunk.get(i).charAt(j) != '?'){
                    if(sequence[j] == '?'){
                        sequence[j] = chunk.get(i).charAt(j);
                    } else if(sequence[j] != chunk.get(i).charAt(j)) return false;
                }
            }
        }
        return true;
    }
}