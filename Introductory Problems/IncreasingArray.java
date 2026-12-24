import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class IncreasingArray {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());
        int arr[] = new int[n];
        StringTokenizer st = new StringTokenizer(bf.readLine());
        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }
        long moves = 0;
        for(int i = 1; i < n; i++){
            if(arr[i]<arr[i-1]){
                
                moves+=(arr[i-1]-arr[i]);
                arr[i] = arr[i-1];
            }
        }
        System.out.println(moves);
    }
}
