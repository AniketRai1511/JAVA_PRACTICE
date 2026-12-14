package practice;
import java.util.*;
public class practice2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={1,2,3,4,5,3,1};

        Map<Integer,Integer> map=new HashMap<>();


        for(int i=0;i< arr.length;i++){
            if(map.containsKey(arr[i])){
                System.out.println(arr[i]+" "+map.get(arr[i]));
                break;
            }

            map.put(arr[i],i);
        }
    }
}
