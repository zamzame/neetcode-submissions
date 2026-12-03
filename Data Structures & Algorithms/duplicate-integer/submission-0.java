class Solution {
    private static boolean hasDuplicate(int[] nums) {
        ArrayList<Integer> numsInt = new ArrayList<>();
        Set<Integer> numsSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        boolean duplicate = false;
        return (nums.length != numsSet.toArray().length);

    }
    public static void main(String args[]){
        int[] nums= new int[]{1, 2, 3, 3};
        System.out.println(hasDuplicate(nums));
    }
}
