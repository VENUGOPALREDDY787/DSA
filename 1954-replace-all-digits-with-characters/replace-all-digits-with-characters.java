class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb =new StringBuilder("");
        int n = s.length();
        for(int i = 0; i< n;i++){
            if(i%2 == 0){
                sb.append(s.charAt(i));
            }else{
               char ch = s.charAt(i-1);
               int count = s.charAt(i)-'0';
               ch+=count;
               sb.append(ch);
            }
        }
        return sb.toString();
    }
}