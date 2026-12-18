import java.util.Set;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> map = new HashSet<>();
        for( int a : nums)
        {
            if(!map.add(a))
            {
                return true;
            }
            
        }
        return false;
        
    }
}