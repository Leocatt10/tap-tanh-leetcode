package MEDIUM;

import java.util.HashSet;
import java.util.Set;


public class lengthOfLongestSubstring {
    
    public int lengthOfLongestSubstring(String s) {

         Set<Character> charSet = new HashSet<>();
        int left = 0;
        int maxLen = 0;
        
        for (int right = 0; right < s.length(); right++) {
            // Nếu ký tự hiện tại đã có trong Set, dịch `left` sang phải để xóa dần
            while (charSet.contains(s.charAt(right))) {
                charSet.remove(s.charAt(left));
                left++;
            }
            
            // Thêm ký tự hiện tại vào Set và cập nhật kết quả
            charSet.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        
        return maxLen;
    }
}
