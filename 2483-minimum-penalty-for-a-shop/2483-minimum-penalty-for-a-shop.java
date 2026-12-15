class Solution {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int penality = 0;
        for(int i = 0; i < n; i++){
            if(customers.charAt(i)== 'Y'){
                penality++;
            }
        }


        int minP = penality;
        int index = 0;


        for(int i = 0; i < n; i++){
            if(customers.charAt(i)== 'Y'){
                penality--;
            }else{
                penality++;
            }

            if(penality < minP  ){
                minP = penality;
                index = i+1;
            }
        }

        return index;
    }
}