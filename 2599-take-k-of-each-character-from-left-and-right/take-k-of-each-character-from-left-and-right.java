class Solution {
    public int takeCharacters(String s, int k) {
        
        int start=0;
        int end=s.length()-1;
        int ca=0;
        int cb=0;
        int cc=0;
        int minutes=0;
        while(start<s.length() && (ca<k || cb<k || cc<k)){
            
            if(s.charAt(start)=='a'){
                ca++;
            }else if(s.charAt(start)=='b'){
                cb++;
            }else{
                cc++;
            }
            minutes++;
            start++;
        }
          if(ca<k || cb<k || cc<k){
            return -1;
        }
        start--;
        int Min=minutes;
        while(start>=0){
            if(s.charAt(start)=='a'){
                ca--;
            }else if(s.charAt(start)=='b'){
                cb--;
            }else{
                cc--;
            } 
    
            while(end>=start && (ca<k || cb<k || cc<k)){
                 if(s.charAt(end)=='a'){
                ca++;
            }else if(s.charAt(end)=='b'){
                cb++;
            }else{
                cc++;
            }
            end--;
            }
            Min=Math.min(Min,s.length()-end-1+start);

            start--;
            
        }
      
         return Min;


        
    }
}