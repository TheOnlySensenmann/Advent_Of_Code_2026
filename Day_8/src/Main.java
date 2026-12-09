import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
//    Seed: abcde
//    Password start: 60
//    Password length: 8


    public static void main(String[] args){
        String seed;
        int passwordStart;
        int passwordLength;
        try {
            var br = new BufferedReader(new FileReader("input.txt"));

            seed = br.readLine().replace("Seed: ","");
            passwordStart = Integer.parseInt(br.readLine().replace("Password start: ",""));
            passwordLength = Integer.parseInt(br.readLine().replace("Password length: ",""));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        int minSize = passwordStart + passwordLength;

        var sb = new StringBuilder(seed);

        for(int i = 0; sb.length() <= minSize; i++){
            var currentPassword = sb.toString();
            var toAppend = new StringBuilder(currentPassword.substring(i, i*2 + 1)).reverse();

            sb.append(toAppend);
        }

        System.out.println(sb.toString().substring(passwordStart - 1, passwordLength + passwordStart - 1));
    }
}