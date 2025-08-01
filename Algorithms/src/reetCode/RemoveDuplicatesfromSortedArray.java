package reetCode;

public class RemoveDuplicatesfromSortedArray {
  
  public static void main(String[] args) {
    int[] nums = {0, 0, 1, 1, 5, 2};
    
    
    int idx = 1;
    
    for(int i = 0; i < nums.length - 1; i++) {
      if(nums[i] != nums[i + 1]) {
//        nums[idx++] = nums[i + 1];
        idx++;
      
      }
    }
    
    System.out.println(idx);
    
    
  }

}
