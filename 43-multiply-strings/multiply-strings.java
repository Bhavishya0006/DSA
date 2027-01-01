class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int a = num1.length();
        int b = num2.length();
        int[] digit = new int[a+b];
        for(int i=a-1;i>=0;i--){
            for(int j=b-1;j>=0;j--){
                int n = num1.charAt(i) - '0';
                int m = num2.charAt(j) - '0';
               int total = n*m + digit[i+j+1];
                digit[i+j+1] = total % 10;
                digit[i+j] += total/10;
            }
        }
            StringBuilder ans = new StringBuilder();
            for(int i : digit){
                if(i == 0 && ans.length() == 0){
                    continue;
                }
                ans.append(i);
            }
            return ans.toString();
    }
}