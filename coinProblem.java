import java.util.*;
public class coinProblem {
    public static void main(String[] args) {
        Integer coin[] = {1,2,5,10,20,50,100,200,500,2000};

        Arrays.sort(coin,Comparator.reverseOrder());

        int countOfCoins = 0;
        int amount = 1098;
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i = 0; i < coin.length; i++){
            if(coin[i] <= amount){
                while(coin[i] <= amount){
                    countOfCoins++;
                    ans.add(coin[i]);
                    amount -= coin[i];
                }
            }
        }
        System.out.println("total min coins used " + countOfCoins);

        for(int i = 0; i < ans.size(); i++){
            System.out.print(ans.get(i) + " ");
        }
        System.out.println();
    }
}
