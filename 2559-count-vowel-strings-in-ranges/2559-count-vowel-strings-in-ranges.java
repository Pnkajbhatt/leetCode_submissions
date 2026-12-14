class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] vowelArray = new int[words.length];

        if(wordIsVowel(words[0])){
            vowelArray[0] = 1;
        }else{
            vowelArray[0] = 0;
        }

        for(int i = 1 ; i < words.length; i++){
           String word = words[i];
           if(wordIsVowel(word)){
            vowelArray[i]=vowelArray[i-1]+1;
           }else{
            vowelArray[i]=vowelArray[i-1];
           }
        }

        for(int i: vowelArray){
            System.out.print(i);
        }
        int[] answer = new int[queries.length];

        for(int i = 0; i < queries.length; i++){
            int b = queries[i][1];
            int a = queries[i][0];

            if(a != 0){
                answer[i] = vowelArray[b] - vowelArray[a-1];
            }else{
                answer[i] = vowelArray[b];
            }

            
        }

        return answer;
    }
    public boolean wordIsVowel(String s){
        if(s.charAt(0) == 'a' || s.charAt(0) == 'e' || s.charAt(0) == 'i' || s.charAt(0) == 'o' || s.charAt(0) == 'u' ){
            if(s.charAt(s.length()-1) == 'a' || s.charAt(s.length()-1) == 'e' || s.charAt(s.length()-1) == 'i' || s.charAt(s.length()-1) == 'o' || s.charAt(s.length()-1) == 'u' ){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
}