import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static final Map<FromTo, String> results = new HashMap<>();

    private static long currentBeginIndex = 0;

    public static void main(String[] args){
        String seed;
        long passwordStart;
        long passwordLength;
        try {
            var br = new BufferedReader(new FileReader("input.txt"));

            seed = br.readLine().replace("Seed: ","");
            passwordStart = Long.parseLong(br.readLine().replace("Password start: ","")) - 1;
            passwordStart += 100000000000000L;
            passwordLength = Long.parseLong(br.readLine().replace("Password length: ",""));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(getStringFromTo(passwordStart, passwordLength, seed));
    }

    private static String getStringFromTo(long passwordStart, long passwordLength, String seed) {
        long minSize = passwordStart + passwordLength;

        var fromTo = new FromTo(passwordStart, minSize);

        if(results.containsKey(fromTo)){
            return results.get(fromTo);
        }

        if(seed.length() > minSize) return seed.substring((int) passwordStart, (int) (passwordStart + passwordLength));


        var start = findNumberOfIterationsBefore(passwordStart - seed.length() + 1);
        var innerCurrentBeginIndex = currentBeginIndex;

        innerCurrentBeginIndex += seed.length();

        StringBuilder s = new StringBuilder();

        if(start == 0){
            s.append(seed.substring((int) passwordStart));
            innerCurrentBeginIndex = passwordStart;
        }

        var diffStartAndActual = passwordStart - innerCurrentBeginIndex;

        for(long i = start + 1; s.length() < passwordLength + diffStartAndActual; i++){
            s.append(new StringBuilder(getStringFromTo(i - 1, i, seed)).reverse());
        }


        var res = s.substring((int) diffStartAndActual, (int) (diffStartAndActual + passwordLength));

        results.put(fromTo, res);
        return res;
    }

    private static long findNumberOfIterationsBefore(long min){
        long res = 0;
        for(long i = 1; true; i++){
            res += i;
            if(res >= min) {
                currentBeginIndex = res - i;
                return i - 1;
            }
        }
    }
}