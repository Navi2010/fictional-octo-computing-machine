public class SorterRunner {
    public static void main(String[] args){
        int [] nums =  {3, 1, 4, 2};

        Sorter s = new Sort();
        s.sort(nums);

        for (int n : nums) {
            System.out.println(n + " ");
        }
    }
}
