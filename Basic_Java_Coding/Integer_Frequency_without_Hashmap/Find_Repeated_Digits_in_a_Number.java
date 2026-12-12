package Basic_Java_Coding.Integer_Frequency_without_Hashmap;
import java.util.ArrayList;
public class Find_Repeated_Digits_in_a_Number {

    public static void main(String args[]){

        int n = 1223344556;
        int temp = n;
        int[] freq = new int[10];


        while(temp>0){
            int last = temp % 10 ;
            freq[last]++;
            temp = temp / 10;
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<10;i++){
            if(freq[i] > 1){
                list.add(i); 
            }
        }

        System.out.println(list);
        


    }
    
}
