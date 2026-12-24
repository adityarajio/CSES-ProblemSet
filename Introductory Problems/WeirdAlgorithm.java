import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class WeirdAlgorithm {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(bf.readLine());
        StringBuilder sb = new StringBuilder();
        while (true) {
            sb.append(n+" ");
            if(n==1) break;
            if(n%2==0){
                n /=2;
            }
            else{
                n = n*3+1;
            }
        }
        System.out.print(sb.toString().trim());
    }
}
