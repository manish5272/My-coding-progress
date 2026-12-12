package Basic_Java_Coding.Integer_Frequency_without_Hashmap;

public class Find_the_Most_Frequent_Integer_Without_sorting {

    public static void main(String args[]){

        int[] arr = {4, 4, 2, 2, 7, 7};
        boolean[] visited = new boolean[arr.length];
        int max = 0;
        int ans=arr[0];
        
        for(int i=0;i<arr.length;i++){

            if(visited[i] == true){
                continue;
            }
            int count = 1;
            for(int j=i+1;j<arr.length;j++){
                
                if(arr[i] ==  arr[j]){
                    count++;
                    visited[j] = true;
                }
            }
            if(count > max || (count == max && arr[i] < ans)){
                ans=arr[i];
                max=count;
            }
        }
        

        
        System.out.println(ans);

    }
    
}
