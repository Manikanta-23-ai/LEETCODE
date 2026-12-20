import java.util.*;
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer>map = new HashMap<>();
        for(int nums : arr)
        {
        map.put(nums,map.getOrDefault(nums,0) + 1);
        }
        Set<Integer> set = new HashSet<>(map.values());
        return set.size() == map.size();
        
    }
}