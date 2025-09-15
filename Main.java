import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static List<Integer> intToArray(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int i : arr) {
            list.add(i);
        }
        return list;

    }

    public static Set<List<Integer>> callGetCombinations(int amount, int[] coins) {
        Set<List<Integer>> coinCombinations = new HashSet<>();
        int[] currentCombination = new int[] { 0, 0, 0, 0 };
        getCombinations(amount, 0, currentCombination, coinCombinations, coins);
        return coinCombinations;
    }

    public static void getCombinations(
            int amount,
            int coinIndex,
            int[] currentCombination,
            Set<List<Integer>> coinCombinations,
            int[] coins) {

        if (amount == 0) {
            coinCombinations.add(intToArray(currentCombination));
            return;
        }
        // Stop recursion if no coins left or negative amount
        if (amount < 0 || coinIndex >= coins.length)
            return;

        // Option 1: take one coin of current type
        currentCombination[coinIndex]++;
        getCombinations(amount - coins[coinIndex], coinIndex, currentCombination, coinCombinations, coins);
        currentCombination[coinIndex]--; // backtrack

        // Option 2: skip current coin and move to next type
        getCombinations(amount, coinIndex + 1, currentCombination, coinCombinations, coins);
    }

    public static void main(String[] args) {

        int n = 12;
        int[] coins = new int[] { 25, 10, 5, 1 };
        System.out.println(callGetCombinations(n, coins));
    }

}