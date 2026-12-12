class Solution283 {
    public void moveZeroes(int[] nums) {
    
    int posicion=0;

    for (int i=0;i<nums.length;i++){
        if (nums[i]!=0){
            nums[posicion]=nums[i];
            posicion++;
        }
    }
    for (int i=posicion;i<nums.length;i++){
        nums[i]=0;
    }
    }
}