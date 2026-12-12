package Basic_Java_Coding.Number_Logic;
import java.util.ArrayList;
import java.util.List;
public class Print_Armstrong_Numbers_in_a_Given_Range {

    public static void main(String args[]){
    int start = 1;
    int end = 500;
    
    System.out.println(armstrongOr(start,end));

    }

    public static List<Integer> armstrongOr(int start,int end){

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=start;i<=end;i++){
            int temp=i;
            int org = i;
            int len = String.valueOf(i).length();
            int sum=0;
            while(temp>0){
                int lastdigit = temp % 10;
                sum = (int)(sum + Math.pow(lastdigit,len));
                temp=temp/10;
            }
            if(sum == org){
                list.add(org);
            }
        }

        return list;
    }
}
