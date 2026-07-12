class Solution {
    
    public static void main(String[] args){
	      int num=-121;
	      if(isPalindrome(num))
	      {
	        System.out.println(num+"is palindrome");
	      }
	      else
	       {
	         System.out.println(num+"is not a palindrome");
	       }
       }
	   
	
	public static boolean isPalindrome(int num) {
            if(num<0)return false;
            
	        int Original=num;
	        int rev=0;
	        while(num != 0){
	            int rem = num % 10;
	            rev = rev * 10 + rem;
	             num= num / 10;
	        }
	        return Original == rev;
	    }

}