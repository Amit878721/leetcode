class Solution {
    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> result = new ArrayList<>(nums.length);
        int mod = 0;
        for (int bit : nums) {
            mod = ((mod << 1) + bit) % 5;
            result.add(mod == 0);
        }
        return result;
    }
}
