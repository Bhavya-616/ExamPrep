public class CheckPalindrome {
      public static boolean isPalindrome(String str) { 
        if (str == null) { 
            return true; 
        } 
         
        // Sanitize string: remove non-alphanumeric characters and make it lowercase 
        String sanitized = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(); 
         
        int left = 0; 
        int right = sanitized.length() - 1; 
         
        while (left < right) { 
            if (sanitized.charAt(left) != sanitized.charAt(right)) { 
                return false; 
            } 
            left++; 
            right--; 
        } 
         
        return true; 
    } 
}
