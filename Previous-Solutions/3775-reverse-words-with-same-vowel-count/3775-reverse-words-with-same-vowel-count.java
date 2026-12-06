class Solution {
    public String reverseWords(String s) {
        String p=s;
        String [] words=p.split(" ");
        int f=countVowel(words[0]);
        for(int i=1;i<words.length;i++){
            if(countVowel(words[i])==f){
                words[i]=new StringBuilder(words[i]).reverse().toString();
            }
        }
        return String.join(" ",words);
    }
    private int countVowel(String word){
        int count=0;
        for(char c:word.toCharArray()){
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
         count++;
        }
        }
        return count;
    }
}