import java.util.Arrays;
import java.util.*;
public class leet {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of array:");
        int [] nums=new int[5];
        for(int i=0;i<5;i++){
            nums[i]=sc.nextInt();
        }

        boolean ans=new leet().abc(nums);
        
        System.out.println(ans);
        

    }
    public boolean abc(int []nums){
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]){
                return true;
            }
        }
        return false;
    }
    
}
