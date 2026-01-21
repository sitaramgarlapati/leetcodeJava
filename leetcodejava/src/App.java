import arrayshashing.TwoSumSolution;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        TwoSumSolution twoSumSolution = new TwoSumSolution();
        int[] nums = {2, 11, 7, 15};
        int target = 9;
        int[] result = twoSumSolution.twoSum(nums, target);
        
        System.out.println("Two Sum Result: [" + result[0] + ", " + result[1] + "]");
        
        
    }
}
