import java.util.ArrayList;
class Solution {
    public int removeElement(int[] nums, int val) {
        ArrayList<Integer> list = new ArrayList<>();
        int k = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != val){
                k++;
                list.add(nums[i]);
            }
        }
        for(int i = 0; i < list.size(); i++){
            nums[i] = list.get(i);
        }
        System.out.println(list);
        return k;
    }
}
