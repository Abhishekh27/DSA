class Solution {
    public int maxProduct(int[] nums) {
        int max = Integer.MIN_VALUE;
        int pro = 1;
        int left = 0;
        int right = nums.length -1;
        int pro2 = 1;
        int sufMax = Integer.MIN_VALUE;
        while(left < nums.length){
            if(pro == 0){
                pro =1;
            }
            pro *= nums[left];
            max = Math.max(pro,max);
            left++;
        }
            while(right >= 0){
            if(pro2 == 0){
                pro2 =1;
            }
            pro2 *= nums[right];
            sufMax = Math.max(pro2,sufMax);
            right--;
        }
        return Math.max(max,sufMax);
    }
}