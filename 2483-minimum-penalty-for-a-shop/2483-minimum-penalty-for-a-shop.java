class Solution {
    public int bestClosingTime(String customers) {
        int[] openArray = new int[customers.length()+1];
        int[] closeArray = new int[customers.length()+1];

        for(int i = customers.length()-1 ;i >= 0 ;i--){
            if(customers.charAt(i) == 'Y'){
                openArray[i] = openArray[i+1]+1;
            }else{
                openArray[i] = openArray[i+1];
            }
        }

        for(int i = 0 ;i < customers.length() ;i++){
            if(customers.charAt(i) == 'N'){
                closeArray[i+1] = closeArray[i]+1;
            }else{
                closeArray[i+1] = closeArray[i];
            }
        }

        int minp = Integer.MAX_VALUE;
        int mini = Integer.MAX_VALUE;
        for(int i : closeArray){
            System.out.print(i);
        }

        for(int i = 0; i < openArray.length; i++){
            if(openArray[i] + closeArray[i] < minp){
                minp = openArray[i] + closeArray[i];
                mini = i;
            }

        }
        
       return mini;
    }
}