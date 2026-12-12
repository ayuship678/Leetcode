class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++) {
            if(nums[i]<0) {
                nums[i]=-(nums[i]);
            }
        }
        Arrays.sort(nums);
       long t1=nums[nums.length-1];
       long t2=nums[nums.length-2];
      long y1=(t1*t2*100000);
      long y2=(t1*t2*(-100000));
      return Math.max(y2,y1);
    }
}