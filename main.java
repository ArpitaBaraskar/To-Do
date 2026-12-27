import java.util.*;

public class main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> map = new ArrayList<>();

        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            map.add(x);
        }

        int max = Integer.MIN_VALUE;
        for(int i = 0; i < map.size(); i++){
            if(map.get(i) > max){
                max = map.get(i);
            }
        }
        System.out.println(max);


        // for(int key : map.keySet()){
        //     System.out.println(key +" "+ map.get(key));
        // }


    }
}
