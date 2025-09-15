import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    static int[] coins = { 25, 10, 5, 1 };

    public static List<Integer> intToArray(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int i : arr) {
            list.add(i);
        }
        return list;

    }

    public static Set<List<Integer>> callGetCombinations(int amount) {
        Set<List<Integer>> coinCombinations = new HashSet<>();
        int[] currentCombination = new int[] { 0, 0, 0, 0 };
        getCombinations(amount, 0, currentCombination, coinCombinations);
        return coinCombinations;
    }

    public static void getCombinations(
            int amount,
            int coinIndex,
            int[] currentCombination,
            Set<List<Integer>> coinCombinations) {

        if (amount == 0) {
            coinCombinations.add(intToArray(currentCombination));
            return;
        }

        if (amount < 0 || coinIndex >= coins.length)
            return;

        currentCombination[coinIndex]++;
        getCombinations(amount - coins[coinIndex], coinIndex, currentCombination, coinCombinations);
        currentCombination[coinIndex]--;

        getCombinations(amount, coinIndex + 1, currentCombination, coinCombinations);
    }

    public static void main(String[] args) {

        int n = 12;
        System.out.println(callGetCombinations(n));
    }

}