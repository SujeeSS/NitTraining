class Solution {
    public boolean isPalindrome(String str) {
        String s= str.replaceAll("[^A-Za-z0-9]","").toLowerCase();
		  String re = new StringBuilder(s).reverse().toString();
		  if(s.equals(re)) {
			//   System.out.println(s+" yes  "+re);
              return true;
		  }else {
			//   System.out.println(s+ " not: "+re);
              return false;
		  }

    }
}
