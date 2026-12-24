import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class MissingNumber {
    public static void main(String[] args) throws IOException   {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());
        int arr[] = new int[n-1];
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(bf.readLine());
        for(int i = 0; i < n-1; i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // Method 1
        // Arrays.sort(arr);
        //  if (arr[0] != 1) {
        //     sb.append(1);
        // }else{
        //     boolean found = false;
        //     for(int i = 1; i < n-1; i++){
        //         if(arr[i]!=arr[i-1]+1){
        //             sb.append(arr[i-1]+1);
        //             found = true;
        //             break;
        //         }
        //     }
        //     if(!found) sb.append(n);
        // }

        // Method 2
        long sum = (long) n*(n+1)/2;
        long arrSum = 0;
        for(int i = 0; i < n-1; i++){
            arrSum += arr[i];
        }

        sb.append(sum-arrSum);

        System.out.println(sb);
    }
}
