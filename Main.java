import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    /**
     * * Function name: intToArray
     * The function below will turn an array of integers into a List<Integer>:
     * - Receive an array of integers
     * - Convert it into a List<Integer>
     * - Keep the same order of elements
     * - Return the list version of the array
     */
    public static List<Integer> intToArray(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int i : arr) {
            list.add(i);
        }
        return list;

    }

    /**
     * *Function name: callMakeChange
     * The function below will call the main function makeChange:
     * - Obtain the amount and the list of coins
     * - Prepare an empty list to hold one combination
     * - Call the recursive function to explore all possibilities
     * - Collect the valid combinations
     * - Return the set of all combinations
     */
    public static Set<List<Integer>> callMakeChange(int amount, int[] coins) {
        Set<List<Integer>> coinCombinations = new HashSet<>();
        int[] currentCombination = new int[] { 0, 0, 0, 0 };
        makeChange(amount, 0, currentCombination, coinCombinations, coins);
        return coinCombinations;
    }

    /**
     * * Function name: makeChange
     * The function below will be responsible for go through all combinations and
     * save the valid ones:
     * - Receive:
     * - The remaining amount to change
     * - The current index of the coin being tested
     * - The current state of the combination (how many coins of each type so far)
     * - The set that stores all valid combinations
     * - The list of available coins
     *
     * - First, check if the remaining amount is zero:
     * → If yes, it means the current combination is valid, so we save it.
     *
     * - If the amount is negative or if we already tested all coins:
     * → Stop the recursion (this path doesn’t give a valid result).
     *
     * - Otherwise, try two possibilities:
     * 1) Use the current coin:
     * - Add one of this coin to the combination
     * - Reduce the amount by the value of this coin
     * - Call makeChange again (stay on the same coin to allow multiples)
     * - After recursion, remove the coin (backtrack) to test other paths
     *
     * 2) Skip the current coin:
     * - Move to the next coin type
     * - Call makeChange again without changing the amount
     *
     * - This way, the recursion explores all possible ways to form the target
     * amount.
     */
    public static void makeChange(
            int amount,
            int coinIndex,
            int[] currentCombination,
            Set<List<Integer>> coinCombinations,
            int[] coins) {

        if (amount == 0) {
            coinCombinations.add(intToArray(currentCombination));
            return;
        }

        if (amount < 0 || coinIndex >= coins.length)
            return;

        // Option 1
        currentCombination[coinIndex]++;
        makeChange(amount - coins[coinIndex], coinIndex, currentCombination, coinCombinations, coins);
        // Option 2
        currentCombination[coinIndex]--;
        makeChange(amount, coinIndex + 1, currentCombination, coinCombinations, coins);
    }

    public static void main(String[] args) {

        int n = 12;
        int[] coins = new int[] { 25, 10, 5, 1 };
        System.out.println(callMakeChange(n, coins));
    }

}