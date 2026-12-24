import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Repitions {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String s = bf.readLine().toString();
        int maxCount = 1;
        int count = 1;
        for(int i = 1; i < s.length(); i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
                maxCount = Math.max(maxCount, count);
            }
            else{
                count = 1;
            }
        }
        System.out.println(maxCount);
    }
}
